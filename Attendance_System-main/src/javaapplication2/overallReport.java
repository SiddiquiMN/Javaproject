package javaapplication2;

import java.awt.Font;
import java.awt.Toolkit;
import java.awt.print.PrinterException;
import java.io.IOException;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class overallReport extends javax.swing.JFrame {

    String course = "JAVA";
    String selectedStatus = "Collegiate";
    int local = 1;
    DefaultTableModel model;

    public overallReport() {
        initComponents();
        setIcon();
        configureTable();
        showOverall();
    }

    public overallReport(String cou, int loc) {
        initComponents();
        this.course = (cou != null && !cou.isEmpty()) ? cou : "JAVA";
        this.local = loc;
        setIcon();
        configureTable();
        showOverall();
    }

    private void configureTable() {
        jTable1.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        jTable1.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        jTable1.setRowHeight(24);
    }

    void showOverall() {
        if (selectedStatus == null && jComboBox1.getSelectedItem() != null) {
            selectedStatus = jComboBox1.getSelectedItem().toString();
        }
        model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        try {
            List<DatabaseManager.OverallRow> rows = DatabaseManager.getOverallReport(course, selectedStatus);
            for (DatabaseManager.OverallRow row : rows) {
                model.addRow(new Object[]{
                    row.name,
                    row.roll,
                    String.format("%.1f%% (%s)", row.percentage, row.status)
                });
            }
        } catch (SQLException ex) {
            Logger.getLogger(overallReport.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        goBack = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Attendance System - Overall Report");
        setMinimumSize(new java.awt.Dimension(915, 785));
        setResizable(false);
        getContentPane().setLayout(null);

        jPanel1.setLayout(null);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "Roll", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(90, 390, 760, 310);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("CRITERIA");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(110, 320, 110, 40);

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Collegiate", "Non Collegiate", "Dis Collegiate" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel1.add(jComboBox1);
        jComboBox1.setBounds(250, 320, 170, 40);

        jButton1.setText("Download PDF");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(350, 710, 240, 30);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/blue (2).jpg"))); // NOI18N
        jPanel1.add(jLabel3);
        jLabel3.setBounds(100, 310, 130, 60);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/MIST_Logo.png"))); // NOI18N
        jPanel1.add(jLabel4);
        jLabel4.setBounds(340, 20, 220, 210);

        goBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/button back.png"))); // NOI18N
        goBack.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        goBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                goBackMouseClicked(evt);
            }
        });
        jPanel1.add(goBack);
        goBack.setBounds(730, 10, 150, 48);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/javaapplication2/BG2.jpg"))); // NOI18N
        jPanel1.add(jLabel2);
        jLabel2.setBounds(0, 0, 900, 750);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 900, 750);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        Object item = jComboBox1.getSelectedItem();
        if (item != null) {
            selectedStatus = item.toString();
            showOverall();
        }
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String statusTitle = (selectedStatus != null) ? selectedStatus : "Collegiate";
        try {
            MessageFormat header = new MessageFormat("List of " + statusTitle + " Students (" + course + ")");
            MessageFormat footer = new MessageFormat("Page {0,number,integer}");
            jTable1.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (PrinterException ex) {
            Logger.getLogger(overallReport.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Print/PDF export failed: " + ex.getMessage(),
                    "Print Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void goBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_goBackMouseClicked
        this.setVisible(false);
        this.dispose();
        try {
            ChoosingPage csp = new ChoosingPage(local);
            csp.setVisible(true);
        } catch (IOException ex) {
            Logger.getLogger(overallReport.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_goBackMouseClicked

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(overallReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new overallReport().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel goBack;
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

    private void setIcon() {
        java.net.URL iconUrl = getClass().getResource("/javaapplication2/MIST_Logo.png");
        if (iconUrl != null) {
            setIconImage(Toolkit.getDefaultToolkit().getImage(iconUrl));
        }
    }
}
