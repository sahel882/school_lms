/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package lk.school.ecole.panel;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;
import lk.school.ecole.connection.MySQL;
import lk.school.ecole.dialog.PaymentDialog;
import lk.school.ecole.gui.HomeScreen;

public class AddPayment extends javax.swing.JPanel {

    private final HomeScreen homescreen;
    private final HashMap<String, Integer> StudentMap;
    private final HashMap<String, Integer> statusMap;

    public AddPayment() {
        this.homescreen = null;
        this.StudentMap = new HashMap<>();
        this.statusMap = new HashMap<>();
        initComponents();
        loadStudent();
        loadStatus();
        StudentPaymentTable();

    }

    private void StudentPaymentTable() {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM `payment`");

            DefaultTableModel dtm = (DefaultTableModel) jTable1.getModel();
            dtm.setRowCount(0);

            while (rs.next()) {
                Vector<String> data = new Vector<>();
                data.add(rs.getString("id"));
                data.add(rs.getString("price"));
                int Student_Id = rs.getInt("student_id");
                int statusId = rs.getInt("status_id");

                String studentName = "";
                String statusName = "";

                for (String st : StudentMap.keySet()) {
                    if (StudentMap.get(st).equals(Student_Id)) {
                        studentName = st;
                    }
                }

                for (String s : statusMap.keySet()) {
                    if (statusMap.get(s).equals(statusId)) {
                        statusName = s;
                    }
                }

                data.add(studentName);
                data.add(statusName);

                dtm.addRow(data);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadStudent() {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM `student`");
            StudentMap.clear();

            while (rs.next()) {
                String student = rs.getString("name");
                int StudentId = rs.getInt("id");
                StudentMap.put(student, StudentId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadStatus() {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM `status`");
            statusMap.clear();

            while (rs.next()) {
                String status = rs.getString("status");
                int StatusId = rs.getInt("id");
                statusMap.put(status, StatusId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToggleButton1 = new javax.swing.JToggleButton();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        jToggleButton1.setText("Add Payment");
        jToggleButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton1ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Add Student Payment");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Price", "Student", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setResizable(false);
            jTable1.getColumnModel().getColumn(1).setResizable(false);
            jTable1.getColumnModel().getColumn(2).setResizable(false);
            jTable1.getColumnModel().getColumn(3).setResizable(false);
        }

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 563, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(jToggleButton1)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jToggleButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jToggleButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton1ActionPerformed
        PaymentDialog productDialog = new PaymentDialog(homescreen, true);
        productDialog.setLocationRelativeTo(homescreen);
        productDialog.setVisible(true);
    }//GEN-LAST:event_jToggleButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JToggleButton jToggleButton1;
    // End of variables declaration//GEN-END:variables
}
