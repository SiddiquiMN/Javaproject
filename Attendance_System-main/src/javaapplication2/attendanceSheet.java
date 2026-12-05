package javaapplication2;

import java.awt.Font;
import java.awt.Toolkit;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class attendanceSheet extends javax.swing.JFrame {

    private static final Pattern ROLL_PATTERN = Pattern.compile("\\b(\\d{6,12})\\b");

    DefaultTableModel model;
    String Cou, da;
    int teacherId = 1;

    public attendanceSheet() {
        setIcon();
        initComponents();
        this.Cou = "JAVA";
        this.da = new SimpleDateFormat("MMM dd,yyyy").format(new Date());
        configureTable();
        showData();
    }

    public attendanceSheet(String Course, String date) {
        this(Course, date, 1);
    }

    public attendanceSheet(String Course, String date, int teacherId) {
        setIcon();
        initComponents();
        this.Cou = (Course != null && !Course.isEmpty()) ? Course : "JAVA";
        this.da = (date != null && !date.isEmpty()) ? date : new SimpleDateFormat("MMM dd,yyyy").format(new Date());
        this.teacherId = teacherId;
        configureTable();
        showData();
    }

    private void configureTable() {
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 24));
        jTable1.getTableHeader().setOpaque(false);
    }

    void showData() {
        courseName.setText(DatabaseManager.getCourseDisplayCode(Cou) + " (" + Cou + ")");
        model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        try {
            List<DatabaseManager.AttendanceEntry> entries = DatabaseManager.getAttendanceSheet(Cou, da);
            for (DatabaseManager.AttendanceEntry entry : entries) {
                model.addRow(new Object[]{entry.roll, entry.name, entry.present});
            }
        } catch (SQLException ex) {
            Logger.getLogger(attendanceSheet.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Failed to load attendance sheet: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        attendanceForm = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        courseName = new javax.swing.JLabel();
        courseCode = new javax.swing.JLabel();
        saveButton = new javax.swing.JLabel();
        chooseFileButton = new javax.swing.JLabel();
        fileChooserField = new javax.swing.JTextField();
        goBack = new javax.swing.JLabel();
        logOutAttendance = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Attendance System - Attendance Sheet");
        setResizable(false);

        attendanceForm.setForeground(new java.awt.Color(255, 255, 255));
        attendanceForm.setMinimumSize(new java.awt.Dimension(868, 506));
        attendanceForm.setPreferredSize(new java.awt.Dimension(876, 748));
        attendanceForm.setLayout(null);

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Present"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setFocusable(false);
        jTable1.setIntercellSpacing(new java.awt.Dimension(0, 0));
        jTable1.setRowHeight(25);
        jTable1.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(jTable1);

        attendanceForm.add(jScrollPane1);
        jScrollPane1.setBounds(170, 370, 620, 350);

        courseName.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        courseName.setForeground(new java.awt.Color(255, 255, 255));
        attendanceForm.add(courseName);
        courseName.setBounds(405, 300, 260, 45);

        courseCode.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        courseCode.setForeground(new java.awt.Color(255, 255, 255));
        courseCode.setText("Course Code:");
        attendanceForm.add(courseCode);
        courseCode.setBounds(190, 300, 180, 45);

        saveButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/button save.png"))); // NOI18N
        saveButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        saveButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                saveButtonMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                saveButtonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                saveButtonMouseExited(evt);
            }
        });
        attendanceForm.add(saveButton);
        saveButton.setBounds(700, 730, 120, 50);

        chooseFileButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/button attach file.png"))); // NOI18N
        chooseFileButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        chooseFileButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                chooseFileButtonMouseClicked(evt);
            }
        });
        attendanceForm.add(chooseFileButton);
        chooseFileButton.setBounds(220, 730, 170, 60);
        attendanceForm.add(fileChooserField);
        fileChooserField.setBounds(400, 740, 270, 40);

        goBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/button back.png"))); // NOI18N
        goBack.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        goBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                goBackMouseClicked(evt);
            }
        });
        attendanceForm.add(goBack);
        goBack.setBounds(50, 10, 150, 48);

        logOutAttendance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/button Sign Out.png"))); // NOI18N
        logOutAttendance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        logOutAttendance.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logOutAttendanceMouseClicked(evt);
            }
        });
        attendanceForm.add(logOutAttendance);
        logOutAttendance.setBounds(720, 10, 150, 60);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        attendanceForm.add(jLabel1);
        jLabel1.setBounds(180, 300, 200, 50);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        attendanceForm.add(jLabel2);
        jLabel2.setBounds(400, 300, 260, 50);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/MIST_Logo.png"))); // NOI18N
        attendanceForm.add(jLabel4);
        jLabel4.setBounds(380, 50, 220, 200);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/BG2.jpg"))); // NOI18N
        attendanceForm.add(jLabel3);
        jLabel3.setBounds(0, 0, 900, 870);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(attendanceForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(attendanceForm, javax.swing.GroupLayout.DEFAULT_SIZE, 865, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void saveButtonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_saveButtonMouseEntered
        java.net.URL url = getClass().getResource("/javaapplication2/button save.png");
        if (url != null) {
            saveButton.setIcon(new javax.swing.ImageIcon(url));
        }
    }//GEN-LAST:event_saveButtonMouseEntered

    private void saveButtonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_saveButtonMouseExited
        java.net.URL url = getClass().getResource("/javaapplication2/button save.png");
        if (url != null) {
            saveButton.setIcon(new javax.swing.ImageIcon(url));
        }
    }//GEN-LAST:event_saveButtonMouseExited

    private void saveButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_saveButtonMouseClicked
        if (jTable1.isEditing() && jTable1.getCellEditor() != null) {
            jTable1.getCellEditor().stopCellEditing();
        }
        int rowCount = jTable1.getRowCount();
        List<DatabaseManager.AttendanceEntry> entries = new ArrayList<>(rowCount);
        for (int i = 0; i < rowCount; i++) {
            String roll = String.valueOf(jTable1.getValueAt(i, 0));
            String name = String.valueOf(jTable1.getValueAt(i, 1));
            Object chkObj = jTable1.getValueAt(i, 2);
            boolean present = (chkObj instanceof Boolean) && (Boolean) chkObj;
            entries.add(new DatabaseManager.AttendanceEntry(roll, name, present));
        }

        try {
            DatabaseManager.SaveResult res = DatabaseManager.saveAttendance(Cou, da, entries);
            summaryPage su = new summaryPage(Cou, da, res.presentCount, res.absentCount, teacherId);
            this.setVisible(false);
            this.dispose();
            su.setVisible(true);
        } catch (SQLException ex) {
            Logger.getLogger(attendanceSheet.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Failed to save attendance: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_saveButtonMouseClicked

    private void chooseFileButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_chooseFileButtonMouseClicked
        JFileChooser chooser = new JFileChooser(DatabaseManager.resolveAppRoot());
        int option = chooser.showOpenDialog(this);
        if (option != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File f = chooser.getSelectedFile();
        if (f == null || !f.exists()) {
            return;
        }
        String filename = f.getAbsolutePath();
        fileChooserField.setText(filename);

        Set<String> rollSet = new HashSet<>();
        try (FileInputStream fis = new FileInputStream(f); Scanner sc = new Scanner(fis)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                Matcher matcher = ROLL_PATTERN.matcher(line);
                while (matcher.find()) {
                    rollSet.add(matcher.group(1));
                }
            }
        } catch (FileNotFoundException ex) {
            Logger.getLogger(attendanceSheet.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "File not found: " + filename, "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (IOException ex) {
            Logger.getLogger(attendanceSheet.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error reading file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int matched = 0;
        int rCount = jTable1.getRowCount();
        for (int l = 0; l < rCount; l++) {
            String rowRoll = String.valueOf(model.getValueAt(l, 0)).trim();
            if (rollSet.contains(rowRoll)) {
                model.setValueAt(Boolean.TRUE, l, 2);
                matched++;
            }
        }
        JOptionPane.showMessageDialog(this,
                "Extracted " + rollSet.size() + " roll ID(s) from file; marked " + matched + " student(s) Present.",
                "Chat Attendance Import", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_chooseFileButtonMouseClicked

    private void goBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_goBackMouseClicked
        this.setVisible(false);
        this.dispose();
        try {
            ChoosingPage cp = new ChoosingPage(teacherId);
            cp.setVisible(true);
        } catch (IOException ex) {
            Logger.getLogger(attendanceSheet.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_goBackMouseClicked

    private void logOutAttendanceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logOutAttendanceMouseClicked
        this.setVisible(false);
        this.dispose();
        LogIn ln = new LogIn();
        ln.setVisible(true);
    }//GEN-LAST:event_logOutAttendanceMouseClicked

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(attendanceSheet.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new attendanceSheet().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel attendanceForm;
    private javax.swing.JLabel chooseFileButton;
    private javax.swing.JLabel courseCode;
    private javax.swing.JLabel courseName;
    private javax.swing.JTextField fileChooserField;
    private javax.swing.JLabel goBack;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel logOutAttendance;
    private javax.swing.JLabel saveButton;
    // End of variables declaration//GEN-END:variables

    private void setIcon() {
        java.net.URL iconUrl = getClass().getResource("/javaapplication2/MIST_Logo.png");
        if (iconUrl != null) {
            setIconImage(Toolkit.getDefaultToolkit().getImage(iconUrl));
        }
    }
}
