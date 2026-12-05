package javaapplication2;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Embedded H2 SQL database manager for the MIST Attendance System.
 * Automatically creates tables and migrates initial records from bundled Excel
 * spreadsheets on first launch (with a built-in fallback seed if .xlsx files are absent).
 */
public final class DatabaseManager {

    private static final Logger LOGGER = Logger.getLogger(DatabaseManager.class.getName());
    private static final DataFormatter FORMATTER = new DataFormatter();
    private static volatile boolean initialized = false;

    public static class Teacher {
        public final int id;
        public final String name;
        public final String userId;
        public final List<String> courses;

        public Teacher(int id, String name, String userId, List<String> courses) {
            this.id = id;
            this.name = name;
            this.userId = userId;
            this.courses = courses;
        }
    }

    public static class AttendanceEntry {
        public final String roll;
        public final String name;
        public boolean present;

        public AttendanceEntry(String roll, String name, boolean present) {
            this.roll = roll;
            this.name = name;
            this.present = present;
        }
    }

    public static class SaveResult {
        public final int presentCount;
        public final int absentCount;

        public SaveResult(int presentCount, int absentCount) {
            this.presentCount = presentCount;
            this.absentCount = absentCount;
        }
    }

    public static class SummaryEntry {
        public final String date;
        public final int presentCount;
        public final int absentCount;

        public SummaryEntry(String date, int presentCount, int absentCount) {
            this.date = date;
            this.presentCount = presentCount;
            this.absentCount = absentCount;
        }
    }

    public static class StudentReportData {
        public final String roll;
        public final String name;
        public final int totalClasses;
        public final int presentClasses;
        public final int absentClasses;
        public final double percentage;
        public final String status;

        public StudentReportData(String roll, String name, int totalClasses, int presentClasses, int absentClasses) {
            this.roll = roll;
            this.name = name;
            this.totalClasses = totalClasses;
            this.presentClasses = presentClasses;
            this.absentClasses = absentClasses;
            this.percentage = totalClasses > 0 ? (presentClasses * 100.0) / totalClasses : 0.0;
            this.status = classifyStatus(this.percentage);
        }
    }

    public static class OverallRow {
        public final String name;
        public final String roll;
        public final double percentage;
        public final String status;

        public OverallRow(String name, String roll, double percentage) {
            this.name = name;
            this.roll = roll;
            this.percentage = percentage;
            this.status = classifyStatus(percentage);
        }
    }

    private DatabaseManager() {
    }

    public static String classifyStatus(double percentage) {
        if (percentage > 75.0) {
            return "Collegiate";
        } else if (percentage >= 60.0) {
            return "Non-Collegiate";
        } else {
            return "Dis-Collegiate";
        }
    }

    public static File resolveAppRoot() {
        File cwd = new File(System.getProperty("user.dir")).getAbsoluteFile();
        if (new File(cwd, "teacherInfo.xlsx").exists() || new File(cwd, "data").exists()) {
            return cwd;
        }
        File parent = cwd.getParentFile();
        if (parent != null && (new File(parent, "teacherInfo.xlsx").exists() || new File(parent, "data").exists())) {
            return parent;
        }
        return cwd;
    }

    private static String getJdbcUrl() {
        File root = resolveAppRoot();
        File dataDir = new File(root, "data");
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
        File dbFile = new File(dataDir, "attendance_db");
        return "jdbc:h2:" + dbFile.getAbsolutePath().replace("\\", "/");
    }

    public static Connection getConnection() throws SQLException {
        ensureInitialized();
        return DriverManager.getConnection(getJdbcUrl(), "sa", "");
    }

    public static synchronized void ensureInitialized() throws SQLException {
        if (initialized) {
            return;
        }
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException ex) {
            throw new SQLException("H2 JDBC driver not found on classpath", ex);
        }

        try (Connection conn = DriverManager.getConnection(getJdbcUrl(), "sa", "")) {
            createSchema(conn);
            if (isEmpty(conn, "teachers")) {
                seedDatabase(conn);
            }
        }
        initialized = true;
    }

    private static void createSchema(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS teachers ("
                    + "teacher_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "name VARCHAR(120) NOT NULL, "
                    + "user_id VARCHAR(50) NOT NULL UNIQUE, "
                    + "password VARCHAR(100) NOT NULL)");

            st.execute("CREATE TABLE IF NOT EXISTS courses ("
                    + "course_code VARCHAR(40) PRIMARY KEY, "
                    + "display_code VARCHAR(30) NOT NULL, "
                    + "course_title VARCHAR(120) NOT NULL)");

            st.execute("CREATE TABLE IF NOT EXISTS teacher_courses ("
                    + "teacher_id INT NOT NULL, "
                    + "course_code VARCHAR(40) NOT NULL, "
                    + "sort_order INT NOT NULL DEFAULT 0, "
                    + "PRIMARY KEY (teacher_id, course_code), "
                    + "FOREIGN KEY (teacher_id) REFERENCES teachers(teacher_id) ON DELETE CASCADE, "
                    + "FOREIGN KEY (course_code) REFERENCES courses(course_code) ON DELETE CASCADE)");

            st.execute("CREATE TABLE IF NOT EXISTS students ("
                    + "roll VARCHAR(30) PRIMARY KEY, "
                    + "name VARCHAR(120) NOT NULL)");

            st.execute("CREATE TABLE IF NOT EXISTS enrollments ("
                    + "course_code VARCHAR(40) NOT NULL, "
                    + "roll VARCHAR(30) NOT NULL, "
                    + "PRIMARY KEY (course_code, roll), "
                    + "FOREIGN KEY (course_code) REFERENCES courses(course_code) ON DELETE CASCADE, "
                    + "FOREIGN KEY (roll) REFERENCES students(roll) ON DELETE CASCADE)");

            st.execute("CREATE TABLE IF NOT EXISTS attendance_records ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "course_code VARCHAR(40) NOT NULL, "
                    + "roll VARCHAR(30) NOT NULL, "
                    + "attendance_date VARCHAR(40) NOT NULL, "
                    + "status VARCHAR(10) NOT NULL, "
                    + "UNIQUE (course_code, roll, attendance_date), "
                    + "FOREIGN KEY (course_code) REFERENCES courses(course_code) ON DELETE CASCADE, "
                    + "FOREIGN KEY (roll) REFERENCES students(roll) ON DELETE CASCADE)");

            st.execute("CREATE TABLE IF NOT EXISTS attendance_summary ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "course_code VARCHAR(40) NOT NULL, "
                    + "attendance_date VARCHAR(40) NOT NULL, "
                    + "present_count INT NOT NULL, "
                    + "absent_count INT NOT NULL, "
                    + "UNIQUE (course_code, attendance_date), "
                    + "FOREIGN KEY (course_code) REFERENCES courses(course_code) ON DELETE CASCADE)");
        }
    }

    private static boolean isEmpty(Connection conn, String tableName) throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + tableName)) {
            return rs.next() && rs.getInt(1) == 0;
        }
    }

    private static void seedDatabase(Connection conn) throws SQLException {
        boolean prevAutoCommit = conn.getAutoCommit();
        conn.setAutoCommit(false);
        try {
            seedCoursesCatalog(conn);
            File root = resolveAppRoot();

            File teacherFile = new File(root, "teacherInfo.xlsx");
            if (teacherFile.exists()) {
                seedTeachersFromExcel(conn, teacherFile);
            } else {
                seedDefaultTeachers(conn);
            }

            boolean seededAnyStudents = false;
            seededAnyStudents |= seedCourseAttendanceFromExcel(conn, "JAVA", new File(root, "java_Attendance.xlsx"));
            seededAnyStudents |= seedCourseAttendanceFromExcel(conn, "DiscreteMath", new File(root, "Discrete.xlsx"));
            seededAnyStudents |= seedCourseAttendanceFromExcel(conn, "DS AlGO", new File(root, "DSAlgo.xlsx"));

            if (!seededAnyStudents) {
                seedDefaultStudents(conn);
            }

            enrollRosterInRemainingCourses(conn);

            seedSummaryFromExcel(conn, "JAVA", new File(root, "javaSummary.xlsx"));
            seedSummaryFromExcel(conn, "DiscreteMath", new File(root, "discreteSummary.xlsx"));
            seedSummaryFromExcel(conn, "DS AlGO", new File(root, "dsSummary.xlsx"));
            backfillMissingSummaries(conn);

            conn.commit();
        } catch (Exception ex) {
            conn.rollback();
            LOGGER.log(Level.SEVERE, "Error seeding database", ex);
            throw new SQLException("Failed to initialize database seed data", ex);
        } finally {
            conn.setAutoCommit(prevAutoCommit);
        }
    }

    private static void seedCoursesCatalog(Connection conn) throws SQLException {
        String[][] catalog = {
            {"JAVA", "CSE-220", "Java & Object-Oriented Programming Lab"},
            {"DiscreteMath", "CSE-101", "Discrete Mathematics"},
            {"DS AlGO", "CSE-215", "Data Structures & Algorithms"},
            {"C", "CSE-105", "Structured Programming Language (C)"},
            {"DBMS", "CSE-301", "Database Management Systems"},
            {"OS", "CSE-305", "Operating Systems"},
            {"Compiler", "CSE-401", "Compiler Design"},
            {"AI", "CSE-405", "Artificial Intelligence"},
            {"DEPT", "CSE-100", "Departmental Sessional"},
            {"OOP", "CSE-205", "Object-Oriented Programming"}
        };
        try (PreparedStatement ps = conn.prepareStatement(
                "MERGE INTO courses (course_code, display_code, course_title) KEY(course_code) VALUES (?, ?, ?)")) {
            for (String[] c : catalog) {
                ps.setString(1, c[0]);
                ps.setString(2, c[1]);
                ps.setString(3, c[2]);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    private static void ensureCourseExists(Connection conn, String courseCode) throws SQLException {
        try (PreparedStatement check = conn.prepareStatement("SELECT 1 FROM courses WHERE course_code = ?")) {
            check.setString(1, courseCode);
            try (ResultSet rs = check.executeQuery()) {
                if (rs.next()) {
                    return;
                }
            }
        }
        try (PreparedStatement ins = conn.prepareStatement(
                "INSERT INTO courses (course_code, display_code, course_title) VALUES (?, ?, ?)")) {
            ins.setString(1, courseCode);
            ins.setString(2, courseCode.toUpperCase());
            ins.setString(3, courseCode);
            ins.executeUpdate();
        }
    }

    private static void seedTeachersFromExcel(Connection conn, File file) throws IOException, SQLException {
        try (FileInputStream fis = new FileInputStream(file); Workbook wb = new XSSFWorkbook(fis)) {
            Sheet sheet = wb.getSheetAt(0);
            int lastRow = sheet.getLastRowNum();
            for (int r = 0; r <= lastRow; r++) {
                Row row = sheet.getRow(r);
                if (row == null) {
                    continue;
                }
                String name = cellText(row.getCell(0));
                String userId = cellText(row.getCell(1));
                String password = cellText(row.getCell(2));
                if (name.isEmpty() || userId.isEmpty()) {
                    continue;
                }
                int teacherId = insertTeacher(conn, name, userId, password);
                int lastCol = row.getLastCellNum();
                int order = 0;
                for (int c = 3; c < lastCol; c++) {
                    String course = cellText(row.getCell(c));
                    if (!course.isEmpty()) {
                        ensureCourseExists(conn, course);
                        insertTeacherCourse(conn, teacherId, course, order++);
                    }
                }
            }
        }
    }

    private static void seedDefaultTeachers(Connection conn) throws SQLException {
        int t1 = insertTeacher(conn, "Rania Mahmud", "mist2201", "ra1234");
        String[] c1 = {"JAVA", "C", "DBMS", "OS"};
        for (int i = 0; i < c1.length; i++) {
            insertTeacherCourse(conn, t1, c1[i], i);
        }
        int t2 = insertTeacher(conn, "Muhaimin Munir", "mist2202", "mu1234");
        String[] c2 = {"DS AlGO", "Compiler", "AI", "DEPT"};
        for (int i = 0; i < c2.length; i++) {
            insertTeacherCourse(conn, t2, c2[i], i);
        }
        int t3 = insertTeacher(conn, "Sumaiya Mustafina", "mist2203", "su1234");
        String[] c3 = {"OOP", "JAVA", "DiscreteMath", "C"};
        for (int i = 0; i < c3.length; i++) {
            insertTeacherCourse(conn, t3, c3[i], i);
        }
    }

    private static int insertTeacher(Connection conn, String name, String userId, String password) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO teachers (name, user_id, password) VALUES (?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, userId);
            ps.setString(3, password);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        throw new SQLException("Failed to retrieve generated teacher_id for " + userId);
    }

    private static void insertTeacherCourse(Connection conn, int teacherId, String courseCode, int order) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "MERGE INTO teacher_courses (teacher_id, course_code, sort_order) KEY(teacher_id, course_code) VALUES (?, ?, ?)")) {
            ps.setInt(1, teacherId);
            ps.setString(2, courseCode);
            ps.setInt(3, order);
            ps.executeUpdate();
        }
    }

    private static boolean seedCourseAttendanceFromExcel(Connection conn, String courseCode, File file)
            throws IOException, SQLException {
        if (!file.exists()) {
            return false;
        }
        ensureCourseExists(conn, courseCode);
        boolean anyRows = false;
        try (FileInputStream fis = new FileInputStream(file); Workbook wb = new XSSFWorkbook(fis)) {
            Sheet sheet = wb.getSheetAt(0);
            Row header = sheet.getRow(0);
            if (header == null) {
                return false;
            }
            int colCount = header.getLastCellNum();
            List<String> dates = new ArrayList<>();
            for (int c = 2; c < colCount; c++) {
                dates.add(cellText(header.getCell(c)));
            }

            try (PreparedStatement studentPs = conn.prepareStatement(
                    "MERGE INTO students (roll, name) KEY(roll) VALUES (?, ?)");
                 PreparedStatement enrollPs = conn.prepareStatement(
                    "MERGE INTO enrollments (course_code, roll) KEY(course_code, roll) VALUES (?, ?)");
                 PreparedStatement attPs = conn.prepareStatement(
                    "MERGE INTO attendance_records (course_code, roll, attendance_date, status) KEY(course_code, roll, attendance_date) VALUES (?, ?, ?, ?)")) {

                int lastRow = sheet.getLastRowNum();
                for (int r = 1; r <= lastRow; r++) {
                    Row row = sheet.getRow(r);
                    if (row == null) {
                        continue;
                    }
                    String roll = cellText(row.getCell(0));
                    String name = cellText(row.getCell(1));
                    if (roll.isEmpty() || name.isEmpty()) {
                        continue;
                    }
                    anyRows = true;
                    studentPs.setString(1, roll);
                    studentPs.setString(2, name);
                    studentPs.addBatch();

                    enrollPs.setString(1, courseCode);
                    enrollPs.setString(2, roll);
                    enrollPs.addBatch();

                    for (int idx = 0; idx < dates.size(); idx++) {
                        String dateStr = dates.get(idx);
                        if (dateStr.isEmpty()) {
                            continue;
                        }
                        String state = cellText(row.getCell(idx + 2));
                        if (state.isEmpty()) {
                            state = "Ab";
                        }
                        attPs.setString(1, courseCode);
                        attPs.setString(2, roll);
                        attPs.setString(3, dateStr);
                        attPs.setString(4, state.equalsIgnoreCase("Pr") ? "Pr" : "Ab");
                        attPs.addBatch();
                    }
                }
                studentPs.executeBatch();
                enrollPs.executeBatch();
                attPs.executeBatch();
            }
        }
        return anyRows;
    }

    private static void seedDefaultStudents(Connection conn) throws SQLException {
        String[][] fallbackStudents = {
            {"202014001", "Abrar Ahmed"},
            {"202014002", "Abrar Faiyaz Khan"},
            {"202014003", "Adib hossain"},
            {"202014005", "Afrin Prapty"},
            {"202014006", "Alisha Kabir"},
            {"202014007", "Arnab Sircar"},
            {"202014008", "Asm Shahrier Parvez"},
            {"202014009", "Bijoya Ghosh"},
            {"202014010", "Chowdhury Farjana"},
            {"202014021", "M N Alam Siddiqui"}
        };
        try (PreparedStatement studentPs = conn.prepareStatement(
                "MERGE INTO students (roll, name) KEY(roll) VALUES (?, ?)");
             PreparedStatement enrollPs = conn.prepareStatement(
                "MERGE INTO enrollments (course_code, roll) KEY(course_code, roll) VALUES (?, ?)")) {
            for (String[] s : fallbackStudents) {
                studentPs.setString(1, s[0]);
                studentPs.setString(2, s[1]);
                studentPs.addBatch();
                for (String course : new String[]{"JAVA", "DiscreteMath", "DS AlGO"}) {
                    enrollPs.setString(1, course);
                    enrollPs.setString(2, s[0]);
                    enrollPs.addBatch();
                }
            }
            studentPs.executeBatch();
            enrollPs.executeBatch();
        }
    }

    private static void enrollRosterInRemainingCourses(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute("INSERT INTO enrollments (course_code, roll) "
                    + "SELECT c.course_code, s.roll FROM courses c CROSS JOIN students s "
                    + "WHERE NOT EXISTS (SELECT 1 FROM enrollments e WHERE e.course_code = c.course_code AND e.roll = s.roll)");
        }
    }

    private static void seedSummaryFromExcel(Connection conn, String courseCode, File file)
            throws IOException, SQLException {
        if (!file.exists()) {
            return;
        }
        try (FileInputStream fis = new FileInputStream(file);
             Workbook wb = new XSSFWorkbook(fis);
             PreparedStatement ps = conn.prepareStatement(
                     "MERGE INTO attendance_summary (course_code, attendance_date, present_count, absent_count) "
                     + "KEY(course_code, attendance_date) VALUES (?, ?, ?, ?)")) {
            Sheet sheet = wb.getSheetAt(0);
            int lastRow = sheet.getLastRowNum();
            for (int r = 1; r <= lastRow; r++) {
                Row row = sheet.getRow(r);
                if (row == null) {
                    continue;
                }
                String date = cellText(row.getCell(0));
                String prStr = cellText(row.getCell(1));
                String abStr = cellText(row.getCell(2));
                if (date.isEmpty() || prStr.isEmpty() || abStr.isEmpty()) {
                    continue;
                }
                try {
                    int pr = (int) Double.parseDouble(prStr);
                    int ab = (int) Double.parseDouble(abStr);
                    ps.setString(1, courseCode);
                    ps.setString(2, date);
                    ps.setInt(3, pr);
                    ps.setInt(4, ab);
                    ps.addBatch();
                } catch (NumberFormatException ignored) {
                }
            }
            ps.executeBatch();
        }
    }

    private static void backfillMissingSummaries(Connection conn) throws SQLException {
        String sql = "INSERT INTO attendance_summary (course_code, attendance_date, present_count, absent_count) "
                + "SELECT ar.course_code, ar.attendance_date, "
                + "SUM(CASE WHEN ar.status = 'Pr' THEN 1 ELSE 0 END), "
                + "SUM(CASE WHEN ar.status <> 'Pr' THEN 1 ELSE 0 END) "
                + "FROM attendance_records ar "
                + "WHERE NOT EXISTS (SELECT 1 FROM attendance_summary s "
                + "WHERE s.course_code = ar.course_code AND s.attendance_date = ar.attendance_date) "
                + "GROUP BY ar.course_code, ar.attendance_date";
        try (Statement st = conn.createStatement()) {
            st.execute(sql);
        }
    }

    private static String cellText(Cell cell) {
        if (cell == null) {
            return "";
        }
        return FORMATTER.formatCellValue(cell).trim();
    }

    public static Teacher authenticateTeacher(String userId, String password) throws SQLException {
        if (userId == null || password == null) {
            return null;
        }
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT teacher_id, name, user_id FROM teachers WHERE user_id = ? AND password = ?")) {
            ps.setString(1, userId.trim());
            ps.setString(2, password.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("teacher_id");
                    String name = rs.getString("name");
                    String uid = rs.getString("user_id");
                    return new Teacher(id, name, uid, getTeacherCourses(conn, id));
                }
            }
        }
        return null;
    }

    public static Teacher getTeacherById(int teacherId) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT teacher_id, name, user_id FROM teachers WHERE teacher_id = ?")) {
            ps.setInt(1, teacherId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Teacher(
                            rs.getInt("teacher_id"),
                            rs.getString("name"),
                            rs.getString("user_id"),
                            getTeacherCourses(conn, teacherId));
                }
            }
        }
        return null;
    }

    private static List<String> getTeacherCourses(Connection conn, int teacherId) throws SQLException {
        List<String> courses = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT course_code FROM teacher_courses WHERE teacher_id = ? ORDER BY sort_order")) {
            ps.setInt(1, teacherId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    courses.add(rs.getString("course_code"));
                }
            }
        }
        return courses;
    }

    public static String getCourseDisplayCode(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            return "N/A";
        }
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT display_code FROM courses WHERE course_code = ?")) {
            ps.setString(1, courseCode);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("display_code");
                }
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.WARNING, "Failed to load display code for " + courseCode, ex);
        }
        return courseCode;
    }

    public static List<AttendanceEntry> getAttendanceSheet(String courseCode, String date) throws SQLException {
        List<AttendanceEntry> list = new ArrayList<>();
        String sql = "SELECT s.roll, s.name, ar.status "
                + "FROM enrollments e "
                + "JOIN students s ON e.roll = s.roll "
                + "LEFT JOIN attendance_records ar ON ar.course_code = e.course_code "
                + "AND ar.roll = e.roll AND ar.attendance_date = ? "
                + "WHERE e.course_code = ? "
                + "ORDER BY s.roll";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, date);
            ps.setString(2, courseCode);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String status = rs.getString("status");
                    boolean present = "Pr".equalsIgnoreCase(status);
                    list.add(new AttendanceEntry(rs.getString("roll"), rs.getString("name"), present));
                }
            }
        }
        return list;
    }

    public static SaveResult saveAttendance(String courseCode, String date, List<AttendanceEntry> entries)
            throws SQLException {
        int presentCount = 0;
        int absentCount = 0;
        try (Connection conn = getConnection()) {
            boolean prevAutoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try (PreparedStatement attPs = conn.prepareStatement(
                    "MERGE INTO attendance_records (course_code, roll, attendance_date, status) "
                    + "KEY(course_code, roll, attendance_date) VALUES (?, ?, ?, ?)");
                 PreparedStatement sumPs = conn.prepareStatement(
                    "MERGE INTO attendance_summary (course_code, attendance_date, present_count, absent_count) "
                    + "KEY(course_code, attendance_date) VALUES (?, ?, ?, ?)")) {

                for (AttendanceEntry entry : entries) {
                    if (entry.present) {
                        presentCount++;
                    } else {
                        absentCount++;
                    }
                    attPs.setString(1, courseCode);
                    attPs.setString(2, entry.roll);
                    attPs.setString(3, date);
                    attPs.setString(4, entry.present ? "Pr" : "Ab");
                    attPs.addBatch();
                }
                attPs.executeBatch();

                sumPs.setString(1, courseCode);
                sumPs.setString(2, date);
                sumPs.setInt(3, presentCount);
                sumPs.setInt(4, absentCount);
                sumPs.executeUpdate();

                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(prevAutoCommit);
            }
        }
        return new SaveResult(presentCount, absentCount);
    }

    public static List<SummaryEntry> getCourseSummaries(String courseCode) throws SQLException {
        List<SummaryEntry> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT attendance_date, present_count, absent_count "
                     + "FROM attendance_summary WHERE course_code = ? ORDER BY id")) {
            ps.setString(1, courseCode);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new SummaryEntry(
                            rs.getString("attendance_date"),
                            rs.getInt("present_count"),
                            rs.getInt("absent_count")));
                }
            }
        }
        return list;
    }

    public static StudentReportData getStudentReport(String courseCode, String roll)
            throws SQLException, rollNotFoundException {
        if (roll == null || roll.trim().isEmpty()) {
            throw new rollNotFoundException("Please enter a valid student roll.");
        }
        String cleanRoll = roll.trim();
        String sql = "SELECT s.roll, s.name, "
                + "COUNT(ar.id) AS total_classes, "
                + "COALESCE(SUM(CASE WHEN ar.status = 'Pr' THEN 1 ELSE 0 END), 0) AS present_classes "
                + "FROM enrollments e "
                + "JOIN students s ON e.roll = s.roll "
                + "LEFT JOIN attendance_records ar ON ar.course_code = e.course_code AND ar.roll = e.roll "
                + "WHERE e.course_code = ? AND e.roll = ? "
                + "GROUP BY s.roll, s.name";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, courseCode);
            ps.setString(2, cleanRoll);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new rollNotFoundException(
                            "Student of roll " + cleanRoll + " hasn't taken " + courseCode);
                }
                int total = rs.getInt("total_classes");
                int present = rs.getInt("present_classes");
                int absent = total - present;
                return new StudentReportData(
                        rs.getString("roll"),
                        rs.getString("name"),
                        total,
                        present,
                        absent);
            }
        }
    }

    public static List<OverallRow> getOverallReport(String courseCode, String criteria) throws SQLException {
        List<OverallRow> result = new ArrayList<>();
        String sql = "SELECT s.name, s.roll, "
                + "COUNT(ar.id) AS total_classes, "
                + "COALESCE(SUM(CASE WHEN ar.status = 'Pr' THEN 1 ELSE 0 END), 0) AS present_classes "
                + "FROM enrollments e "
                + "JOIN students s ON e.roll = s.roll "
                + "LEFT JOIN attendance_records ar ON ar.course_code = e.course_code AND ar.roll = e.roll "
                + "WHERE e.course_code = ? "
                + "GROUP BY s.name, s.roll "
                + "ORDER BY s.roll";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, courseCode);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int total = rs.getInt("total_classes");
                    int present = rs.getInt("present_classes");
                    double pct = total > 0 ? (present * 100.0) / total : 0.0;
                    boolean matches;
                    if ("Non Collegiate".equals(criteria)) {
                        matches = pct >= 60.0 && pct <= 75.0;
                    } else if ("Dis Collegiate".equals(criteria)) {
                        matches = pct < 60.0;
                    } else if ("Collegiate".equals(criteria)) {
                        matches = pct > 75.0;
                    } else {
                        matches = true;
                    }
                    if (matches) {
                        result.add(new OverallRow(rs.getString("name"), rs.getString("roll"), pct));
                    }
                }
            }
        }
        return result;
    }

    public static Map<String, Integer> getDatabaseStats() throws SQLException {
        Map<String, Integer> stats = new LinkedHashMap<>();
        String[] tables = {"teachers", "courses", "students", "attendance_records", "attendance_summary"};
        try (Connection conn = getConnection(); Statement st = conn.createStatement()) {
            for (String table : tables) {
                try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + table)) {
                    if (rs.next()) {
                        stats.put(table, rs.getInt(1));
                    }
                }
            }
        }
        return stats;
    }
}
