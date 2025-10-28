/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package lk.school.ecole.panel;

import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;
import lk.school.ecole.connection.MySQL;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;

public class ExamTable extends javax.swing.JPanel {

    private final HashMap<String, Integer> GradeMap;
    private final HashMap<String, Integer> statusMap;

    public ExamTable() {
        this.GradeMap = new HashMap<>();
        this.statusMap = new HashMap<>();
        initComponents();
        loadBatch();
        loadStatus();
        loadExamReportData();
    }

    private void loadExamReportData() {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM `exams`");

            DefaultTableModel dtm = (DefaultTableModel) jTable1.getModel();

            while (rs.next()) {
                Vector<String> data = new Vector<>();
                data.add(rs.getString("id"));
                data.add(rs.getString("exam"));
                data.add(rs.getString("date"));
                int GradeId = rs.getInt("grade_id");
                int statusId = rs.getInt("status_id");

                String Grade = "";
                String statusName = "";

                for (String g : GradeMap.keySet()) {
                    if (GradeMap.get(g).equals(GradeId)) {
                        Grade = g;
                    }
                }

                for (String s : statusMap.keySet()) {
                    if (statusMap.get(s).equals(statusId)) {
                        statusName = s;
                    }
                }

                data.add(Grade);
                data.add(statusName);

                dtm.addRow(data);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadBatch() {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM `grade`");
            GradeMap.clear();

            while (rs.next()) {
                String Grade = rs.getString("grade");
                int GradeId = rs.getInt("id");
                GradeMap.put(Grade, GradeId);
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

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Exam Report");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Exam Subject", "Date", "Grade", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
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
            jTable1.getColumnModel().getColumn(4).setResizable(false);
        }

        jButton1.setText("Get exam report");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 409, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
            InputStream filePath = getClass()
                    .getClassLoader()
                    .getResourceAsStream("lk/school/ecole/report/exam_report.jasper");
            HashMap<String, Object> parameter = new HashMap<>();

            JRTableModelDataSource jRTableModelDataSource = new JRTableModelDataSource(jTable1.getModel());

            JasperPrint fillReport = JasperFillManager.fillReport(filePath, parameter, jRTableModelDataSource);
            JasperViewer.viewReport(fillReport);
        } catch (JRException e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
