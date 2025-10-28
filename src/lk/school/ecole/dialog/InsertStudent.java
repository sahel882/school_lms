/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package lk.school.ecole.dialog;

import com.formdev.flatlaf.FlatIntelliJLaf;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import lk.school.ecole.connection.MySQL;
import lk.school.ecole.validation.Validator;

public class InsertStudent extends javax.swing.JDialog {

    private final HashMap<String, Integer> statusMap;
    private final HashMap<String, Integer> gradeMap;

    public static final Logger InsertLogger = Logger.getLogger(InsertStudent.class.getName());

    static {
        try {
            FileHandler handler = new FileHandler("StudentInsert.log", true);
            handler.setFormatter(new SimpleFormatter());
            InsertLogger.addHandler(handler);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public InsertStudent(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.statusMap = new HashMap<>();
        this.gradeMap = new HashMap<>();
        loadStatus();
        loadGrade();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        Mobile = new javax.swing.JLabel();
        StudentName = new javax.swing.JTextField();
        mobile = new javax.swing.JFormattedTextField();
        jPanel11 = new javax.swing.JPanel();
        JLabel3 = new javax.swing.JLabel();
        JLabel5 = new javax.swing.JLabel();
        Dob = new javax.swing.JFormattedTextField();
        Status = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        JLabel4 = new javax.swing.JLabel();
        Grade = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Add Student Info");

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setLayout(new java.awt.GridLayout(2, 2, 10, 5));

        jLabel12.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        jLabel12.setText("Student Full Name");
        jPanel10.add(jLabel12);

        Mobile.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Mobile.setText("Mobile");
        jPanel10.add(Mobile);

        StudentName.setFont(new java.awt.Font("Segoe UI Semibold", 1, 15)); // NOI18N
        jPanel10.add(StudentName);
        jPanel10.add(mobile);

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setLayout(new java.awt.GridLayout(2, 2, 10, 5));

        JLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        JLabel3.setText("Date of Birth");
        jPanel11.add(JLabel3);

        JLabel5.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        JLabel5.setText("Status");
        jPanel11.add(JLabel5);

        Dob.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(new java.text.SimpleDateFormat("yyyy-MM-dd"))));
        jPanel11.add(Dob);

        Status.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        Status.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StatusActionPerformed(evt);
            }
        });
        jPanel11.add(Status);

        jButton1.setBackground(new java.awt.Color(0, 153, 255));
        jButton1.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Add Student");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        JLabel4.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        JLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JLabel4.setText("Grade");

        Grade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        Grade.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GradeActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 638, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(JLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Grade, 0, 314, Short.MAX_VALUE))
                .addGap(164, 164, 164))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Grade, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 650, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 397, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
            String name = StudentName.getText();
            String number = mobile.getText();
            String statusText = Status.getSelectedItem().toString();
            int statusId = statusMap.get(statusText);
            String selectedGrade = Grade.getSelectedItem().toString();
            int GradeId = gradeMap.get(selectedGrade);
            String dob = Dob.getText().trim();

            if (!Validator.ValidMobile(number)) {
                return;
            }

            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date date = sdf.parse(dob);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid date format. Please use Year, Month and Date.");
                return;
            }

            String query = "INSERT INTO `student` (`name`, `mobile`, `dob`, `grade_id`, `status_id`) VALUES ('"
                    + name + "', '" + number + "', '" + dob + "','" + GradeId + "', '" + statusId + "')";

            MySQL.execute(query);
            JOptionPane.showMessageDialog(this, "Student inserted successfully!");

        } catch (Exception e) {
            InsertLogger.warning("Error While Inserting Student Info");
            JOptionPane.showMessageDialog(this, "Error inserting subject.");
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void StatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StatusActionPerformed

    }//GEN-LAST:event_StatusActionPerformed

    private void GradeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GradeActionPerformed

    }//GEN-LAST:event_GradeActionPerformed

    private void loadGrade() {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM `grade`");

            Vector<String> gradeList = new Vector<>();
            gradeList.add("Select Grade");
            gradeMap.clear();

            while (rs.next()) {
                String grade = rs.getString("grade");
                gradeMap.put(grade, rs.getInt("id"));
                gradeList.add(grade);
            }

            DefaultComboBoxModel<String> dcm = new DefaultComboBoxModel<>(gradeList);
            Grade.setModel(dcm);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadStatus() {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM status");

            Vector<String> statusList = new Vector<>();
            statusList.add("Select Status");
            statusMap.clear();

            while (rs.next()) {
                String status = rs.getString("status");
                statusMap.put(status, rs.getInt("id"));
                statusList.add(status);
            }

            DefaultComboBoxModel<String> dcm = new DefaultComboBoxModel<>(statusList);
            Status.setModel(dcm);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public JComboBox<String> getGrade() {
        return Grade;
    }

    public HashMap<String, Integer> getgradeMap() {
        return gradeMap;
    }

    public JComboBox<String> getstatus() {
        return Status;
    }

    public HashMap<String, Integer> getstatusMap() {
        return statusMap;
    }

    public static void main(String args[]) {

        FlatIntelliJLaf.setup();

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                InsertStudent dialog = new InsertStudent(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });  
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JFormattedTextField Dob;
    private javax.swing.JComboBox<String> Grade;
    private javax.swing.JLabel JLabel3;
    private javax.swing.JLabel JLabel4;
    private javax.swing.JLabel JLabel5;
    private javax.swing.JLabel Mobile;
    private javax.swing.JComboBox<String> Status;
    private javax.swing.JTextField StudentName;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JFormattedTextField mobile;
    // End of variables declaration//GEN-END:variables
}
