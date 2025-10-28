/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package lk.school.ecole.dialog;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import lk.school.ecole.connection.MySQL;

public class PaymentDialog extends javax.swing.JDialog {

    private final HashMap<String, Integer> studentMap;
    private final HashMap<String, Integer> statusMap;

    public PaymentDialog(java.awt.Frame parent, boolean modal) {
        this.studentMap = new HashMap<>();
        this.statusMap = new HashMap<>();
        initComponents();
        loadStudents();
        loadStatus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel28 = new javax.swing.JPanel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        StudentName = new javax.swing.JComboBox<>();
        jButton14 = new javax.swing.JButton();
        jPanel27 = new javax.swing.JPanel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        price = new javax.swing.JTextField();
        Status = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel28.setBackground(new java.awt.Color(255, 255, 255));

        jLabel53.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        jLabel53.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel53.setText("Add Student Payment");

        jLabel54.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel54.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel54.setText("Student Name");

        StudentName.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jButton14.setBackground(new java.awt.Color(51, 102, 255));
        jButton14.setFont(new java.awt.Font("Cambria", 1, 16)); // NOI18N
        jButton14.setForeground(new java.awt.Color(255, 255, 255));
        jButton14.setText("Add Payment");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });

        jPanel27.setBackground(new java.awt.Color(255, 255, 255));
        jPanel27.setLayout(new java.awt.GridLayout(2, 2, 10, 5));

        jLabel55.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        jLabel55.setText("Price");
        jPanel27.add(jLabel55);

        jLabel56.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        jLabel56.setText("Status");
        jPanel27.add(jLabel56);

        price.setFont(new java.awt.Font("Segoe UI Semibold", 1, 15)); // NOI18N
        jPanel27.add(price);

        Status.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel27.add(Status);

        javax.swing.GroupLayout jPanel28Layout = new javax.swing.GroupLayout(jPanel28);
        jPanel28.setLayout(jPanel28Layout);
        jPanel28Layout.setHorizontalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel28Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel27, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel53, javax.swing.GroupLayout.DEFAULT_SIZE, 618, Short.MAX_VALUE)
                    .addComponent(jLabel54, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(StudentName, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(jPanel28Layout.createSequentialGroup()
                .addGap(203, 203, 203)
                .addComponent(jButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel28Layout.setVerticalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel28Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel53)
                .addGap(28, 28, 28)
                .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(StudentName, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(jPanel27, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(37, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel28, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel28, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        try {
            String Price = price.getText();
            String selectedStudent = StudentName.getSelectedItem().toString();
            int StudentId = studentMap.get(selectedStudent);
            String statusText = Status.getSelectedItem().toString();
            int statusId = statusMap.get(statusText);

            String query = "INSERT INTO `payment` (`price`, `student_id`, `status_id`)"
                    + " VALUES ('"+ Price + "', '" + StudentId + "', '" + statusId + "')";

            MySQL.execute(query);
            JOptionPane.showMessageDialog(this, "Subject inserted successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error inserting subject.");
        }
    }//GEN-LAST:event_jButton14ActionPerformed

    private void loadStudents() {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM `student`");

            Vector<String> StudentList = new Vector<>();
            StudentList.add("Select Student");
            studentMap.clear();

            while (rs.next()) {
                String student = rs.getString("name");
                studentMap.put(student, rs.getInt("id"));
                StudentList.add(student);
            }

            DefaultComboBoxModel<String> dcm = new DefaultComboBoxModel(StudentList);
            StudentName.setModel(dcm);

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

            DefaultComboBoxModel<String> dcm = new DefaultComboBoxModel(statusList);
            Status.setModel(dcm);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public JComboBox<String> getStudent() {
        return StudentName;
    }

    public JComboBox<String> getstatus() {
        return Status;
    }

    public HashMap<String, Integer> getstudentMap() {
        return studentMap;
    }

    public HashMap<String, Integer> getstatusMap() {
        return statusMap;
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                PaymentDialog dialog = new PaymentDialog(new javax.swing.JFrame(), true);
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
    private javax.swing.JComboBox<String> Status;
    private javax.swing.JComboBox<String> StudentName;
    private javax.swing.JButton jButton14;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JTextField price;
    // End of variables declaration//GEN-END:variables
}
