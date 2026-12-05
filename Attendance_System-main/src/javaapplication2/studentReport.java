package javaapplication2;

import java.awt.Toolkit;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class studentReport extends javax.swing.JFrame {

    String cours = "JAVA";
    int local = 1;

    public studentReport() {
        initComponents();
        subPanel.setVisible(false);
        setIcon();
    }

    public studentReport(String cou, int row) {
        setIcon();
        initComponents();
        subPanel.setVisible(false);
        this.cours = (cou != null && !cou.isEmpty()) ? cou : "JAVA";
        this.local = row;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        rollField = new javax.swing.JTextField();
        goBack = new javax.swing.JLabel();
        reportButton = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        subPanel = new javax.swing.JPanel();
        reportLabel = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        totalClassLabel = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        presentClasses = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        absentClass = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        stateLabel = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Attendance System - Student Report");
        setResizable(false);

        mainPanel.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Enter Roll:");
        mainPanel.add(jLabel2);
        jLabel2.setBounds(30, 250, 130, 50);

        rollField.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        rollField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rollFieldActionPerformed(evt);
            }
        });
        mainPanel.add(rollField);
        rollField.setBounds(160, 260, 180, 40);

        goBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/button back.png"))); // NOI18N
        goBack.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        goBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                goBackMouseClicked(evt);
            }
        });
        mainPanel.add(goBack);
        goBack.setBounds(680, 10, 150, 48);

        reportButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/button report preview.png"))); // NOI18N
        reportButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        reportButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reportButtonMouseClicked(evt);
            }
        });
        mainPanel.add(reportButton);
        reportButton.setBounds(390, 250, 210, 60);

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/button overall.png"))); // NOI18N
        jLabel6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        mainPanel.add(jLabel6);
        jLabel6.setBounds(680, 250, 140, 50);

        subPanel.setBackground(new java.awt.Color(0, 153, 153));
        subPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 204), 3));
        subPanel.setForeground(new java.awt.Color(255, 255, 255));
        subPanel.setLayout(null);

        reportLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        reportLabel.setForeground(new java.awt.Color(255, 255, 255));
        reportLabel.setText("Report of  ");
        subPanel.add(reportLabel);
        reportLabel.setBounds(180, 10, 150, 50);

        nameLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        nameLabel.setForeground(new java.awt.Color(255, 255, 255));
        subPanel.add(nameLabel);
        nameLabel.setBounds(310, 10, 420, 50);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Total Classes:");
        subPanel.add(jLabel1);
        jLabel1.setBounds(70, 90, 170, 30);

        totalClassLabel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        totalClassLabel.setForeground(new java.awt.Color(255, 255, 255));
        subPanel.add(totalClassLabel);
        totalClassLabel.setBounds(320, 90, 90, 30);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Present :");
        subPanel.add(jLabel3);
        jLabel3.setBounds(70, 140, 160, 30);

        presentClasses.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        presentClasses.setForeground(new java.awt.Color(255, 255, 255));
        subPanel.add(presentClasses);
        presentClasses.setBounds(240, 140, 80, 30);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Absent :");
        subPanel.add(jLabel5);
        jLabel5.setBounds(400, 130, 110, 40);

        absentClass.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        absentClass.setForeground(new java.awt.Color(255, 255, 255));
        subPanel.add(absentClass);
        absentClass.setBounds(520, 130, 100, 30);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Attendance Status : ");
        subPanel.add(jLabel7);
        jLabel7.setBounds(70, 190, 240, 40);

        stateLabel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        stateLabel.setForeground(new java.awt.Color(255, 255, 255));
        subPanel.add(stateLabel);
        stateLabel.setBounds(330, 190, 380, 40);

        mainPanel.add(subPanel);
        subPanel.setBounds(10, 320, 900, 310);

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/MIST_Logo.png"))); // NOI18N
        mainPanel.add(jLabel8);
        jLabel8.setBounds(350, 0, 220, 200);

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        mainPanel.add(jLabel9);
        jLabel9.setBounds(20, 250, 130, 50);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/BG2.jpg"))); // NOI18N
        mainPanel.add(jLabel4);
        jLabel4.setBounds(0, -40, 910, 690);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 910, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 623, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        this.setVisible(false);
        this.dispose();
        overallReport or = new overallReport(cours, local);
        or.setVisible(true);
    }//GEN-LAST:event_jLabel6MouseClicked

    private void loadReport() {
        String roll = rollField.getText();
        try {
            DatabaseManager.StudentReportData report = DatabaseManager.getStudentReport(cours, roll);
            nameLabel.setText(report.name);
            totalClassLabel.setText(Integer.toString(report.totalClasses));
            presentClasses.setText(Integer.toString(report.presentClasses));
            absentClass.setText(Integer.toString(report.absentClasses));
            stateLabel.setText(String.format("%s (%.1f%%)", report.status, report.percentage));
            subPanel.setVisible(true);
        } catch (rollNotFoundException ex) {
            subPanel.setVisible(false);
            JOptionPane.showMessageDialog(this, ex.toString(), "Not Found", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            Logger.getLogger(studentReport.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void reportButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportButtonMouseClicked
        loadReport();
    }//GEN-LAST:event_reportButtonMouseClicked

    private void goBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_goBackMouseClicked
        this.setVisible(false);
        this.dispose();
        try {
            ChoosingPage csp = new ChoosingPage(local);
            csp.setVisible(true);
        } catch (IOException ex) {
            Logger.getLogger(studentReport.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_goBackMouseClicked

    private void rollFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rollFieldActionPerformed
        loadReport();
    }//GEN-LAST:event_rollFieldActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(studentReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new studentReport().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel absentClass;
    private javax.swing.JLabel goBack;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JLabel presentClasses;
    private javax.swing.JLabel reportButton;
    private javax.swing.JLabel reportLabel;
    private javax.swing.JTextField rollField;
    private javax.swing.JLabel stateLabel;
    private javax.swing.JPanel subPanel;
    private javax.swing.JLabel totalClassLabel;
    // End of variables declaration//GEN-END:variables

    private void setIcon() {
        java.net.URL iconUrl = getClass().getResource("/javaapplication2/MIST_Logo.png");
        if (iconUrl != null) {
            setIconImage(Toolkit.getDefaultToolkit().getImage(iconUrl));
        }
    }
}
