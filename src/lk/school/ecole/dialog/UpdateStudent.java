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

public class UpdateStudent extends javax.swing.JDialog {

    private final HashMap<String, Integer> statusMap;
    private final HashMap<String, Integer> studentMap;
    private final HashMap<String, Integer> gradeMap;

    public static final Logger UpdateLogger = Logger.getLogger(UpdateStudent.class.getName());

    static {
        try {
            FileHandler handler = new FileHandler("StudentUpdate.log", true);
            handler.setFormatter(new SimpleFormatter());
            UpdateLogger.addHandler(handler);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public UpdateStudent(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.statusMap = new HashMap<>();
        this.studentMap = new HashMap<>();
        this.gradeMap = new HashMap<>();
        loadStudentNames();
        loadStudents();
        loadStatus();
        loadGrade();

        StudentName.addActionListener(e -> {
            String selectedName = StudentName.getSelectedItem().toString();
            if (!selectedName.equals("Select Student")) {
                loadStudentDetails(selectedName);
            } else {
                mobile.setText("");
                Dob.setText("");
                Status.setSelectedIndex(0);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        Mobile = new javax.swing.JLabel();
        StudentName = new javax.swing.JComboBox<>();
        mobile = new javax.swing.JTextField();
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
        jLabel2.setText("Update Student Info");

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setLayout(new java.awt.GridLayout(2, 2, 10, 5));

        jLabel12.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        jLabel12.setText("Student Full Name");
        jPanel10.add(jLabel12);

        Mobile.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        Mobile.setText("Mobile");
        jPanel10.add(Mobile);

        StudentName.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel10.add(StudentName);

        mobile.setFont(new java.awt.Font("Segoe UI Semibold", 1, 15)); // NOI18N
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
        jButton1.setText("Update Student Info");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        JLabel4.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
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
                .addComponent(JLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(164, 164, 164))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(163, 163, 163)
                .addComponent(Grade, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Grade, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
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

    private void StatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StatusActionPerformed

    }//GEN-LAST:event_StatusActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
            String name = StudentName.getSelectedItem().toString();
            if ("Select Student".equals(name)) {
                JOptionPane.showMessageDialog(this, "Please select a student to update.");
                return;
            }

            String number = mobile.getText().trim();
            String statusText = Status.getSelectedItem().toString();
            int statusId = statusMap.get(statusText);
            String dob = Dob.getText().trim();
            String selectedGrade = Grade.getSelectedItem().toString();
            int GradeId = gradeMap.get(selectedGrade);

            if (!Validator.ValidMobile(number)) {
                JOptionPane.showMessageDialog(this, "Invalid mobile number.");
                return;
            }

            try {
                new SimpleDateFormat("yyyy-MM-dd").parse(dob);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid date format. Please use yyyy-MM-dd.");
                return;
            }

            String query
                    = "UPDATE student SET mobile = '" + number + "', dob = '" + dob + "',"
                    + " grade_id = '" + GradeId + "', status_id = '" + statusId + "' WHERE name = '" + name + "'";

            MySQL.execute(query);
            JOptionPane.showMessageDialog(this, "Student info updated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            UpdateLogger.warning("Error While Updating Student Info");
            JOptionPane.showMessageDialog(this, "Error updating student info.");
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void GradeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GradeActionPerformed

    }//GEN-LAST:event_GradeActionPerformed

    private void loadStudentDetails(String selectedName) {
        try {
            ResultSet rs = MySQL.execute("SELECT * FROM student WHERE name = '" + selectedName + "'");

            if (rs.next()) {
                mobile.setText(rs.getString("mobile"));
                Dob.setText(rs.getString("dob"));

                int statusId = rs.getInt("status_id");
                for (String key : statusMap.keySet()) {
                    if (statusMap.get(key) == statusId) {
                        Status.setSelectedItem(key);
                        break;
                    }
                }

                int GradeId = rs.getInt("grade_id");
                for (String key : gradeMap.keySet()) {
                    if (gradeMap.get(key) == GradeId) {
                        Grade.setSelectedItem(key);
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

            StudentName.setModel(new DefaultComboBoxModel<>(students));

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

    public JComboBox<String> getGrade() {
        return Grade;
    }

    public HashMap<String, Integer> getgradeMap() {
        return gradeMap;
    }

    public JComboBox<String> getStudent() {
        return StudentName;
    }

    public HashMap<String, Integer> getstudentMap() {
        return studentMap;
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
                UpdateStudent dialog = new UpdateStudent(new javax.swing.JFrame(), true);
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
    private javax.swing.JComboBox<String> StudentName;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JTextField mobile;
    // End of variables declaration//GEN-END:variables
}
