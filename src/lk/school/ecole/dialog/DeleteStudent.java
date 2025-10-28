/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package lk.school.ecole.dialog;

import com.formdev.flatlaf.FlatIntelliJLaf;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import lk.school.ecole.connection.MySQL;

public class DeleteStudent extends javax.swing.JDialog {

    private final HashMap<String, Integer> statusMap;
    private final HashMap<String, Integer> studentMap;

    public static final Logger DeleteLogger = Logger.getLogger(DeleteStudent.class.getName());

    static {
        try {
            FileHandler handler = new FileHandler("Delete.log", true);
            handler.setFormatter(new SimpleFormatter());
            DeleteLogger.addHandler(handler);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public DeleteStudent(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.statusMap = new HashMap<>();
        this.studentMap = new HashMap<>();
        loadStatus();
        loadStudentNames();
        loadStudents();

        StudentName3.addActionListener(e -> {
            String selectedName = StudentName3.getSelectedItem().toString();
            if (!selectedName.equals("Select Student")) {
                loadStudentDetails(selectedName);
            } else {
                mobile3.setText("");
                Dob3.setText("");
                Status3.setSelectedIndex(0);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        Mobile3 = new javax.swing.JLabel();
        StudentName3 = new javax.swing.JComboBox<>();
        mobile3 = new javax.swing.JTextField();
        jPanel17 = new javax.swing.JPanel();
        JLabel9 = new javax.swing.JLabel();
        JLabel10 = new javax.swing.JLabel();
        Dob3 = new javax.swing.JFormattedTextField();
        Status3 = new javax.swing.JComboBox<>();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel5.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Delete Student Info");

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setLayout(new java.awt.GridLayout(2, 2, 10, 5));

        jLabel15.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        jLabel15.setText("Student Full Name");
        jPanel16.add(jLabel15);

        Mobile3.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Mobile3.setText("Mobile");
        jPanel16.add(Mobile3);

        StudentName3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel16.add(StudentName3);

        mobile3.setEditable(false);
        mobile3.setFont(new java.awt.Font("Segoe UI Semibold", 1, 15)); // NOI18N
        jPanel16.add(mobile3);

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));
        jPanel17.setLayout(new java.awt.GridLayout(2, 2, 10, 5));

        JLabel9.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        JLabel9.setText("Date of Birth");
        jPanel17.add(JLabel9);

        JLabel10.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        JLabel10.setText("Status");
        jPanel17.add(JLabel10);

        Dob3.setEditable(false);
        Dob3.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(new java.text.SimpleDateFormat("yyyy-MM-dd"))));
        jPanel17.add(Dob3);

        Status3.setEditable(true);
        Status3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        Status3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Status3ActionPerformed(evt);
            }
        });
        jPanel17.add(Status3);

        jButton4.setBackground(new java.awt.Color(0, 153, 255));
        jButton4.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Delete Student Info");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel17, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel16, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 638, Short.MAX_VALUE)
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 650, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 397, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Status3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Status3ActionPerformed

    }//GEN-LAST:event_Status3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        try {
            String name = StudentName3.getSelectedItem().toString();
            if ("Select Student".equals(name)) {
                JOptionPane.showMessageDialog(this, "Please select a student to delete.");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete " + name + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            int studentId = studentMap.get(name);

            String query = "DELETE FROM exams WHERE student_id = '" + studentId + "'";
            MySQL.execute(query);

            String query2 = "DELETE FROM student WHERE id = '" + studentId + "'";
            MySQL.execute(query2);

            JOptionPane.showMessageDialog(this, "Student deleted successfully!");

            loadStudentNames();
            loadStudents();

            mobile3.setText("");
            Dob3.setText("");
            Status3.setSelectedIndex(0);
            StudentName3.setSelectedIndex(0);

        } catch (Exception e) {
            e.printStackTrace();
            DeleteLogger.warning("Error While Deleting Student Info");
            JOptionPane.showMessageDialog(this, "Error deleting student info.");
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void loadStudentDetails(String selectedName) {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM student WHERE name = '" + selectedName + "'");

            if (rs.next()) {
                mobile3.setText(rs.getString("mobile"));
                Dob3.setText(rs.getString("dob"));

                int statusId = rs.getInt("status_id");
                
                for (String key : statusMap.keySet()) {
                    if (statusMap.get(key) == statusId) {
                        Status3.setSelectedItem(key);
                        break;
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Student not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadStudentNames() {
        try {
            ResultSet rs = MySQL.execute("SELECT name FROM student");
            Vector<String> students = new Vector<>();
            students.add("Select Student");

            while (rs.next()) {
                students.add(rs.getString("name"));
            }

            StudentName3.setModel(new DefaultComboBoxModel<>(students));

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
            Status3.setModel(dcm);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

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
            StudentName3.setModel(dcm);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public JComboBox<String> getStudent() {
        return StudentName3;
    }

    public HashMap<String, Integer> getstudentMap() {
        return studentMap;
    }

    public JComboBox<String> getstatus() {
        return Status3;
    }

    public HashMap<String, Integer> getstatusMap() {
        return statusMap;
    }

    public static void main(String args[]) {

        FlatIntelliJLaf.setup();

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                DeleteStudent dialog = new DeleteStudent(new javax.swing.JFrame(), true);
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
    private javax.swing.JFormattedTextField Dob3;
    private javax.swing.JLabel JLabel10;
    private javax.swing.JLabel JLabel9;
    private javax.swing.JLabel Mobile3;
    private javax.swing.JComboBox<String> Status3;
    private javax.swing.JComboBox<String> StudentName3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField mobile3;
    // End of variables declaration//GEN-END:variables
}
