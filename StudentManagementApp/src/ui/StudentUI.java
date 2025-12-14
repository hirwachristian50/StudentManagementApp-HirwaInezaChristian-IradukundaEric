package ui;

import model.Student;
import service.StudentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.regex.Pattern;

public class StudentUI extends JFrame {

    // Components
    private JTextField txtId, txtRegno, txtName, txtEmail, txtAge;
    private JComboBox<String> cmbGender, cmbCourse;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnLoad;
    private JTable table;
    private DefaultTableModel tableModel;

    private StudentService studentService;

    public StudentUI() {
        studentService = new StudentService(); // initialize service

        setTitle("Student Management System");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Create GUI
        createFormPanel();
        createTablePanel();

        setVisible(true);
    }

    // Form panel
    private void createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Student Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // ID
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("ID:"), gbc);

        gbc.gridx = 1;
        txtId = new JTextField();
        txtId.setEnabled(false);
        panel.add(txtId, gbc);

        // Reg No
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Reg No:"), gbc);

        gbc.gridx = 1;
        txtRegno = new JTextField();
        panel.add(txtRegno, gbc);

        // Name
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        txtName = new JTextField();
        panel.add(txtName, gbc);

        // Email
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        txtEmail = new JTextField();
        panel.add(txtEmail, gbc);

        // Gender
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Gender:"), gbc);

        gbc.gridx = 1;
        cmbGender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        panel.add(cmbGender, gbc);

        // Age
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Age:"), gbc);

        gbc.gridx = 1;
        txtAge = new JTextField();
        panel.add(txtAge, gbc);

        // Course
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Course:"), gbc);

        gbc.gridx = 1;
        cmbCourse = new JComboBox<>(new String[]{"Computer Science", "Mathematics", "Physics", "Chemistry"});
        panel.add(cmbCourse, gbc);

        // Buttons panel
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");
        btnLoad = new JButton("Load Data");
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnLoad);

        panel.add(buttonPanel, gbc);

        add(panel, BorderLayout.NORTH);

        // Add button actions
        addActionListeners();
    }

    // Table panel
    private void createTablePanel() {
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new String[]{"ID", "RegNo", "Name", "Email", "Gender", "Age", "Course"});

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // Row selection
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) {
                    txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    txtRegno.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtName.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    txtEmail.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    cmbGender.setSelectedItem(tableModel.getValueAt(selectedRow, 4).toString());
                    txtAge.setText(tableModel.getValueAt(selectedRow, 5).toString());
                    cmbCourse.setSelectedItem(tableModel.getValueAt(selectedRow, 6).toString());
                }
            }
        });
    }

    // Button Actions
    private void addActionListeners() {
        // ADD
        btnAdd.addActionListener(e -> {
            if (!validateInputs()) return;

            try {
                Student student = new Student(
                        0, // ID auto-generated
                        txtRegno.getText(),
                        txtName.getText(),
                        txtEmail.getText(),
                        cmbGender.getSelectedItem().toString(),
                        Integer.parseInt(txtAge.getText()),
                        cmbCourse.getSelectedItem().toString()
                );

                if (studentService.addStudent(student)) {
                    JOptionPane.showMessageDialog(this, "Student added successfully!");
                    loadStudentData();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add student.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age must be a valid number.");
            }
        });

        // UPDATE
        btnUpdate.addActionListener(e -> {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a student to update.");
                return;
            }
            if (!validateInputs()) return;

            try {
                Student student = new Student(
                        Integer.parseInt(txtId.getText()),
                        txtRegno.getText(),
                        txtName.getText(),
                        txtEmail.getText(),
                        cmbGender.getSelectedItem().toString(),
                        Integer.parseInt(txtAge.getText()),
                        cmbCourse.getSelectedItem().toString()
                );

                if (studentService.updateStudent(student)) {
                    JOptionPane.showMessageDialog(this, "Student updated successfully!");
                    loadStudentData();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update student.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age must be a valid number.");
            }
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a student to delete.");
                return;
            }

            int id = Integer.parseInt(txtId.getText());
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this student?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (studentService.deleteStudent(id)) {
                    JOptionPane.showMessageDialog(this, "Student deleted successfully!");
                    loadStudentData();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete student.");
                }
            }
        });

        // CLEAR
        btnClear.addActionListener(e -> clearFields());

        // LOAD DATA
        btnLoad.addActionListener(e -> loadStudentData());
    }

    // Input validation
    private boolean validateInputs() {
        if (txtRegno.getText().isEmpty() || txtName.getText().isEmpty() || txtEmail.getText().isEmpty() || txtAge.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return false;
        }

        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        if (!Pattern.matches(emailRegex, txtEmail.getText())) {
            JOptionPane.showMessageDialog(this, "Invalid email format.");
            return false;
        }

        String regnoRegex = "^[A-Za-z0-9]+$";
        if (!Pattern.matches(regnoRegex, txtRegno.getText())) {
            JOptionPane.showMessageDialog(this, "Invalid registration number. Use letters and numbers only.");
            return false;
        }

        try {
            int age = Integer.parseInt(txtAge.getText());
            if (age < 10 || age > 100) {
                JOptionPane.showMessageDialog(this, "Age must be between 10 and 100.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a valid number.");
            return false;
        }

        return true;
    }

    // Load students into table
    private void loadStudentData() {
        tableModel.setRowCount(0);
        List<Student> students = studentService.getAllStudents();
        for (Student s : students) {
            tableModel.addRow(new Object[]{
                    s.getId(),
                    s.getRegno(),
                    s.getName(),
                    s.getEmail(),
                    s.getGender(),
                    s.getAge(),
                    s.getCourse()
            });
        }
    }

    // Clear input fields
    private void clearFields() {
        txtId.setText("");
        txtRegno.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtAge.setText("");
        cmbGender.setSelectedIndex(0);
        cmbCourse.setSelectedIndex(0);
    }

    // Main
    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentUI::new);
    }
}
