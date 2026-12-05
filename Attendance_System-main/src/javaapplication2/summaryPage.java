package javaapplication2;

import java.awt.Font;
import java.awt.Toolkit;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class summaryPage extends javax.swing.JFrame {
    DefaultTableModel model;
    int pr, ab;
    int teacherId = 1;
    String course, dat;

    public summaryPage() {
        initComponents();
        setIcon();
    }

    public summaryPage(String cou, String da, int p, int a) {
        this(cou, da, p, a, 1);
    }

    public summaryPage(String cou, String da, int p, int a, int teacherId) {
        initComponents();
        setIcon();
        this.pr = p;
        this.ab = a;
        this.course = cou;
        this.dat = da;
        this.teacherId = teacherId;
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 24));
        jTable1.getTableHeader().setOpaque(false);
        showSummary();
    }

    void showSummary() {
        dateLabel.setText(dat);
        presentCnt.setText(Integer.toString(pr));
        absCnt.setText(Integer.toString(ab));

        model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        if (course == null || course.isEmpty()) {
            return;
        }
        try {
            List<DatabaseManager.SummaryEntry> rows = DatabaseManager.getCourseSummaries(course);
            for (DatabaseManager.SummaryEntry entry : rows) {
                model.addRow(new Object[]{entry.date, entry.presentCount, entry.absentCount});
            }
        } catch (SQLException ex) {
            Logger.getLogger(summaryPage.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Failed to load summary: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        presentStudentLabel = new javax.swing.JLabel();
        absentStudentLabel = new javax.swing.JLabel();
        headline = new javax.swing.JLabel();
        presentCnt = new javax.swing.JLabel();
        absCnt = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        dateLabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        goBack = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Attendance System - Daily Summary");
        setMinimumSize(new java.awt.Dimension(677, 379));
        setResizable(false);

        jPanel1.setLayout(null);

        presentStudentLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        presentStudentLabel.setForeground(new java.awt.Color(255, 255, 255));
        presentStudentLabel.setText("Present Student    :");
        jPanel1.add(presentStudentLabel);
        presentStudentLabel.setBounds(110, 310, 220, 32);

        absentStudentLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        absentStudentLabel.setForeground(new java.awt.Color(255, 255, 255));
        absentStudentLabel.setText("Absent Student    :");
        jPanel1.add(absentStudentLabel);
        absentStudentLabel.setBounds(110, 370, 220, 30);

        headline.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        headline.setForeground(new java.awt.Color(255, 255, 255));
        headline.setText("Attendance Date");
        jPanel1.add(headline);
        headline.setBounds(120, 230, 210, 40);

        presentCnt.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        presentCnt.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(presentCnt);
        presentCnt.setBounds(380, 310, 140, 30);

        absCnt.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        absCnt.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(absCnt);
        absCnt.setBounds(380, 370, 140, 30);

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date", "Present", "Absent"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setRowHeight(25);
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(140, 480, 690, 300);

        dateLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        dateLabel.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(dateLabel);
        dateLabel.setBounds(365, 230, 190, 40);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Previous Attendance Summary");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(295, 420, 380, 40);

        goBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/button back.png"))); // NOI18N
        goBack.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        goBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                goBackMouseClicked(evt);
            }
        });
        jPanel1.add(goBack);
        goBack.setBounds(20, 10, 150, 48);

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/button Sign Out.png"))); // NOI18N
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel2);
        jLabel2.setBounds(730, 10, 150, 50);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/MIST_Logo.png"))); // NOI18N
        jPanel1.add(jLabel3);
        jLabel3.setBounds(350, 0, 220, 210);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        jPanel1.add(jLabel5);
        jLabel5.setBounds(100, 230, 230, 50);

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        jPanel1.add(jLabel6);
        jLabel6.setBounds(100, 300, 230, 50);

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        jPanel1.add(jLabel7);
        jLabel7.setBounds(350, 300, 210, 50);

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        jPanel1.add(jLabel8);
        jLabel8.setBounds(100, 360, 230, 50);

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        jPanel1.add(jLabel9);
        jLabel9.setBounds(350, 360, 210, 50);

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        jPanel1.add(jLabel10);
        jLabel10.setBounds(285, 420, 390, 50);

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        jPanel1.add(jLabel11);
        jLabel11.setBounds(350, 230, 210, 50);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/BG2.jpg"))); // NOI18N
        jPanel1.add(jLabel4);
        jLabel4.setBounds(-10, 0, 900, 820);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 899, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 822, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void goBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_goBackMouseClicked
        this.setVisible(false);
        this.dispose();
        try {
            ChoosingPage cp = new ChoosingPage(teacherId);
            cp.setVisible(true);
        } catch (IOException ex) {
            Logger.getLogger(summaryPage.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_goBackMouseClicked

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        LogIn ln = new LogIn();
        this.setVisible(false);
        this.dispose();
        ln.setVisible(true);
    }//GEN-LAST:event_jLabel2MouseClicked

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(summaryPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new summaryPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel absCnt;
    private javax.swing.JLabel absentStudentLabel;
    private javax.swing.JLabel dateLabel;
    private javax.swing.JLabel goBack;
    private javax.swing.JLabel headline;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel presentCnt;
    private javax.swing.JLabel presentStudentLabel;
    // End of variables declaration//GEN-END:variables

    private void setIcon() {
        java.net.URL iconUrl = getClass().getResource("/javaapplication2/MIST_Logo.png");
        if (iconUrl != null) {
            setIconImage(Toolkit.getDefaultToolkit().getImage(iconUrl));
        }
    }
}
