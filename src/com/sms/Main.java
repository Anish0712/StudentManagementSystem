package com.sms;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

public class Main extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtId, txtName, txtAge,
            txtGender, txtEmail, txtCourse, txtPhone;

    private JTextField txtUniversalSearch;

    private JTable table;
    private DefaultTableModel model;

    private JLabel lblTotalStudents;
    private JLabel lblTotalCourses;

    private JComboBox<String> cmbCourseFilter;

    private StudentDAO dao = new StudentDAO();

    private final Color NAVY = new Color(28, 43, 75);
    private final Color BLUE = new Color(48, 91, 150);
    private final Color LIGHT_BG = new Color(240, 244, 249);
    private final Color WHITE = Color.WHITE;

    public Main() {

        setTitle("Student Management System");
        setSize(1050, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(LIGHT_BG);

        // Header
        JPanel header = new JPanel(new GridLayout(3, 1));
        header.setBackground(NAVY);
        header.setPreferredSize(new Dimension(1050, 110));

        JLabel title = new JLabel(
                "STUDENT MANAGEMENT SYSTEM",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
                "Manage Student Records Efficiently",
                SwingConstants.CENTER);

        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(220, 229, 242));

        JButton btnLogout = new JButton("Logout");

        btnLogout.setFont(new Font("Arial", Font.BOLD, 12));
        btnLogout.setForeground(WHITE);
        btnLogout.setBackground(new Color(180, 55, 55));
        btnLogout.setFocusPainted(false);
        btnLogout.setBorderPainted(false);
        btnLogout.setPreferredSize(new Dimension(100, 30));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnLogout.addActionListener(e -> logoutAdmin());

        header.add(title);
        header.add(subtitle);
        header.add(btnLogout);

        add(header, BorderLayout.NORTH);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(LIGHT_BG);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Dashboard
        JPanel dashboardPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 15, 0));

        dashboardPanel.setBackground(LIGHT_BG);

        JPanel studentCard = createDashboardCard();

        JLabel studentTitle = new JLabel("TOTAL STUDENTS");
        studentTitle.setFont(new Font("Arial", Font.BOLD, 13));
        studentTitle.setForeground(NAVY);

        lblTotalStudents = new JLabel("0");
        lblTotalStudents.setFont(new Font("Arial", Font.BOLD, 26));
        lblTotalStudents.setForeground(BLUE);

        studentCard.add(studentTitle, BorderLayout.NORTH);
        studentCard.add(lblTotalStudents, BorderLayout.CENTER);

        JPanel courseCard = createDashboardCard();

        JLabel courseTitle = new JLabel("TOTAL COURSES");
        courseTitle.setFont(new Font("Arial", Font.BOLD, 13));
        courseTitle.setForeground(NAVY);

        lblTotalCourses = new JLabel("0");
        lblTotalCourses.setFont(new Font("Arial", Font.BOLD, 26));
        lblTotalCourses.setForeground(new Color(40, 120, 75));

        courseCard.add(courseTitle, BorderLayout.NORTH);
        courseCard.add(lblTotalCourses, BorderLayout.CENTER);

        dashboardPanel.add(studentCard);
        dashboardPanel.add(courseCard);

        mainPanel.add(dashboardPanel, BorderLayout.NORTH);

        // Center Content
        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setBackground(LIGHT_BG);

        // Student Form
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 12, 12));
        formPanel.setBackground(WHITE);

        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 223, 235)),
                BorderFactory.createTitledBorder("Student Details")
        ));

        txtId = new JTextField();
        txtId.setEditable(false);

        txtName = new JTextField();
        txtAge = new JTextField();
        txtGender = new JTextField();
        txtEmail = new JTextField();
        txtCourse = new JTextField();
        txtPhone = new JTextField();

        addFormField(formPanel, "Student ID:", txtId);
        addFormField(formPanel, "Name:", txtName);
        addFormField(formPanel, "Age:", txtAge);
        addFormField(formPanel, "Gender:", txtGender);
        addFormField(formPanel, "Email:", txtEmail);
        addFormField(formPanel, "Course:", txtCourse);
        addFormField(formPanel, "Phone:", txtPhone);

        centerPanel.add(formPanel, BorderLayout.NORTH);

        // Universal Search Panel
        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 8));

        searchPanel.setBackground(WHITE);

        searchPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 223, 235)),
                "Search Students"));

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));
        searchLabel.setForeground(NAVY);

        txtUniversalSearch = new JTextField();
        txtUniversalSearch.setFont(
                new Font("Arial", Font.PLAIN, 13));
        txtUniversalSearch.setPreferredSize(
                new Dimension(300, 30));

        txtUniversalSearch.setToolTipText(
                "Search by ID, Name, Email or Course");

        JButton btnUniversalSearch = createButton(
                "Search", new Color(100, 75, 160));

        JButton btnClearSearch = createButton(
                "Clear Search", new Color(90, 105, 125));

        searchPanel.add(searchLabel);
        searchPanel.add(txtUniversalSearch);
        searchPanel.add(btnUniversalSearch);
        searchPanel.add(btnClearSearch);

        // Course Filter
        JPanel filterPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 8));

        filterPanel.setBackground(WHITE);

        filterPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 223, 235)),
                "Filter Students by Course"));

        JLabel filterLabel = new JLabel("Select Course:");
        filterLabel.setFont(new Font("Arial", Font.BOLD, 13));
        filterLabel.setForeground(NAVY);

        cmbCourseFilter = new JComboBox<>();
        cmbCourseFilter.setPreferredSize(new Dimension(220, 30));
        cmbCourseFilter.setFont(new Font("Arial", Font.PLAIN, 13));

        JButton btnFilter = createButton(
                "Apply Filter", BLUE);

        JButton btnReset = createButton(
                "Show All", new Color(90, 105, 125));

        filterPanel.add(filterLabel);
        filterPanel.add(cmbCourseFilter);
        filterPanel.add(btnFilter);
        filterPanel.add(btnReset);

        // Student Table
        model = new DefaultTableModel(
                new String[]{"ID", "Name", "Age", "Gender",
                        "Email", "Course", "Phone"}, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(207, 222, 244));
        table.setSelectionForeground(NAVY);
        table.setGridColor(new Color(225, 230, 238));

        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(WHITE);
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13));

        table.getTableHeader().setPreferredSize(
                new Dimension(0, 35));

        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i)
                    .setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 223, 235)),
                "Student Records"));

        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.setBackground(LIGHT_BG);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(LIGHT_BG);

        topPanel.add(searchPanel);
        topPanel.add(filterPanel);

        tablePanel.add(topPanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        centerPanel.add(tablePanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 5, 10));

        buttonPanel.setBackground(LIGHT_BG);

        JButton btnAdd = createButton(
                "Add Student", new Color(40, 120, 75));

        JButton btnView = createButton(
                "View Students", BLUE);

        JButton btnSearch = createButton(
                "Search ID", new Color(100, 75, 160));

        JButton btnSearchName = createButton(
                "Search Name", new Color(70, 110, 160));

        JButton btnUpdate = createButton(
                "Update", new Color(210, 140, 35));

        JButton btnDelete = createButton(
                "Delete", new Color(180, 55, 55));

        JButton btnClear = createButton(
                "Clear", new Color(90, 105, 125));

        JButton btnExport = createButton(
                "Export CSV", new Color(30, 130, 110));

        JButton btnImport = createButton(
                "Import CSV", new Color(40, 145, 90));

        JButton[] buttons = {
                btnAdd, btnView, btnSearch, btnSearchName,
                btnUpdate, btnDelete, btnClear,
                btnExport, btnImport
        };

        for (JButton button : buttons) {
            button.setPreferredSize(new Dimension(105, 38));
            buttonPanel.add(button);
        }

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        // Button Actions
        btnAdd.addActionListener(e -> addStudent());

        btnView.addActionListener(e -> {
            loadStudents();

            int count = model.getRowCount();

            if (count > 0) {
                JOptionPane.showMessageDialog(this,
                        count + " student record(s) displayed successfully!",
                        "View Students",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "No student records found!",
                        "View Students",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnSearch.addActionListener(e -> searchStudent());
        btnSearchName.addActionListener(e -> searchStudentByName());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnClear.addActionListener(e -> clearFields());

        btnFilter.addActionListener(e -> filterStudents());

        btnReset.addActionListener(e -> {
            cmbCourseFilter.setSelectedIndex(0);
            txtUniversalSearch.setText("");
            loadStudents();
        });

        btnExport.addActionListener(e -> exportCSV());
        btnImport.addActionListener(e -> importCSV());

        // Universal Search Actions
        btnUniversalSearch.addActionListener(
                e -> universalSearch());

        txtUniversalSearch.addActionListener(
                e -> universalSearch());

        btnClearSearch.addActionListener(e -> {
            txtUniversalSearch.setText("");
            cmbCourseFilter.setSelectedIndex(0);
            loadStudents();
        });

        // Table Row Selection
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && table.getSelectedRow() != -1) {

                int row = table.getSelectedRow();

                txtId.setText(model.getValueAt(row, 0).toString());
                txtName.setText(model.getValueAt(row, 1).toString());
                txtAge.setText(model.getValueAt(row, 2).toString());
                txtGender.setText(model.getValueAt(row, 3).toString());
                txtEmail.setText(model.getValueAt(row, 4).toString());
                txtCourse.setText(model.getValueAt(row, 5).toString());
                txtPhone.setText(model.getValueAt(row, 6).toString());
            }
        });

        loadStudents();

        setVisible(true);
    }

    // Admin Logout
    private void logoutAdmin() {

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame();
        }
    }

    // Dashboard Card Design
    private JPanel createDashboardCard() {

        JPanel card = new JPanel(new BorderLayout(10, 5));

        card.setBackground(WHITE);
        card.setPreferredSize(new Dimension(230, 75));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(215, 223, 235)),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        return card;
    }

    // Update Dashboard
    private void updateDashboard() {

        lblTotalStudents.setText(
                String.valueOf(dao.getStudentCount()));

        lblTotalCourses.setText(
                String.valueOf(dao.getCourseCount()));
    }

    // Load Course Dropdown
    private void loadCourseFilter() {

        String selectedCourse =
                (String) cmbCourseFilter.getSelectedItem();

        cmbCourseFilter.removeAllItems();

        cmbCourseFilter.addItem("All Courses");

        List<String> courses = dao.getAllCourses();

        for (String course : courses) {
            cmbCourseFilter.addItem(course);
        }

        if (selectedCourse != null) {
            cmbCourseFilter.setSelectedItem(selectedCourse);
        }

        if (cmbCourseFilter.getSelectedIndex() == -1) {
            cmbCourseFilter.setSelectedIndex(0);
        }
    }

    // Apply Course Filter
    private void filterStudents() {

        String selectedCourse =
                (String) cmbCourseFilter.getSelectedItem();

        if (selectedCourse == null
                || selectedCourse.equals("All Courses")) {

            loadStudents();
            return;
        }

        List<Student> students =
                dao.getStudentsByCourse(selectedCourse);

        displayStudents(students);

        JOptionPane.showMessageDialog(this,
                students.size() + " student(s) found in "
                        + selectedCourse + ".");
    }

    // Universal Search
    private void universalSearch() {

        String keyword = txtUniversalSearch.getText().trim();

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter an ID, Name, Email or Course to search.");
            txtUniversalSearch.requestFocus();
            return;
        }

        List<Student> students = dao.searchStudents(keyword);

        displayStudents(students);

        if (students.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "No matching student records found.",
                    "Search Results",
                    JOptionPane.INFORMATION_MESSAGE);

        } else {

            JOptionPane.showMessageDialog(this,
                    students.size() + " matching student(s) found.",
                    "Search Results",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Display Students in Table
    private void displayStudents(List<Student> students) {

        model.setRowCount(0);

        for (Student s : students) {

            model.addRow(new Object[]{
                    s.getId(),
                    s.getName(),
                    s.getAge(),
                    s.getGender(),
                    s.getEmail(),
                    s.getCourse(),
                    s.getPhone()
            });
        }

        table.clearSelection();
    }

    // Form Field Design
    private void addFormField(
            JPanel panel, String label, JTextField field) {

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        lbl.setForeground(NAVY);

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(200, 30));

        panel.add(lbl);
        panel.add(field);
    }

    // Button Design
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(125, 38));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // Add Student
    private void addStudent() {

        try {

            Student student = getStudentFromForm(0);

            if (dao.addStudent(student)) {

                JOptionPane.showMessageDialog(this,
                        "Student Added Successfully!");

                loadStudents();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Unable to Add Student!");
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Something went wrong while adding student.");
        }
    }

    // View All Students
    private void loadStudents() {

        List<Student> students = dao.getAllStudents();

        displayStudents(students);

        updateDashboard();
        loadCourseFilter();
    }

    // Search Student by ID
    private void searchStudent() {

        try {

            String idText = txtId.getText().trim();

            int id = Integer.parseInt(idText);

            if (id <= 0) {
                throw new NumberFormatException();
            }

            Student s = dao.searchStudentById(id);

            if (s != null) {

                txtName.setText(s.getName());
                txtAge.setText(String.valueOf(s.getAge()));
                txtGender.setText(s.getGender());
                txtEmail.setText(s.getEmail());
                txtCourse.setText(s.getCourse());
                txtPhone.setText(s.getPhone());

                JOptionPane.showMessageDialog(this,
                        "Student Found Successfully!");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Student Not Found!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Select a student or enter a valid Student ID.");
        }
    }

    // Search Students by Name
    private void searchStudentByName() {

        String name = JOptionPane.showInputDialog(
                this,
                "Enter Student Name:"
        );

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        List<Student> students =
                dao.searchStudentsByName(name.trim());

        displayStudents(students);

        if (students.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "No Student Found!");

        } else {

            JOptionPane.showMessageDialog(this,
                    students.size() + " Student(s) Found!");
        }
    }

    // Update Student
    private void updateStudent() {

        try {

            int id = Integer.parseInt(txtId.getText().trim());

            if (id <= 0) {
                throw new NumberFormatException();
            }

            Student student = getStudentFromForm(id);

            if (dao.updateStudent(student)) {

                JOptionPane.showMessageDialog(this,
                        "Student Updated Successfully!");

                loadStudents();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Student Not Found or Update Failed!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Select a student or enter a valid Student ID.");

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Something went wrong while updating student.");
        }
    }

    // Delete Student
    private void deleteStudent() {

        try {

            int id = Integer.parseInt(txtId.getText().trim());

            if (id <= 0) {
                throw new NumberFormatException();
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                if (dao.deleteStudent(id)) {

                    JOptionPane.showMessageDialog(this,
                            "Student Deleted Successfully!");

                    loadStudents();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Student Not Found!");
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Select a student or enter a valid Student ID.");
        }
    }
    
    // Export All Students to CSV
    private void exportCSV() {

        List<Student> students = dao.getAllStudents();

        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setDialogTitle("Save Student Records as CSV");
        fileChooser.setSelectedFile(
                new File("StudentRecords.csv"));

        int result = fileChooser.showSaveDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = fileChooser.getSelectedFile();

        String filePath = file.getAbsolutePath();

        if (!filePath.toLowerCase().endsWith(".csv")) {
            file = new File(filePath + ".csv");
        }

        if (file.exists()) {

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "File already exists. Do you want to replace it?",
                    "Confirm Overwrite",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
        }

        String[] headers = {
                "ID", "Name", "Age", "Gender",
                "Email", "Course", "Phone"
        };

        try (java.io.BufferedWriter writer =
                Files.newBufferedWriter(
                        file.toPath(), StandardCharsets.UTF_8)) {

            writer.write("\uFEFF");
            writer.write(String.join(",", headers));
            writer.newLine();

            for (Student s : students) {

                writer.write(
                        s.getId() + ","
                        + escapeCSV(s.getName()) + ","
                        + s.getAge() + ","
                        + escapeCSV(s.getGender()) + ","
                        + escapeCSV(s.getEmail()) + ","
                        + escapeCSV(s.getCourse()) + ","
                        + escapeCSV(s.getPhone())
                );

                writer.newLine();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Student Records Exported Successfully!\n\n"
                            + "Total Records: " + students.size()
                            + "\nSaved At: " + file.getAbsolutePath(),
                    "Export Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error exporting CSV file:\n" + e.getMessage(),
                    "Export Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Handle Special Characters in CSV
    private String escapeCSV(String value) {

        if (value == null) {
            return "\"\"";
        }

        if (value.matches("^[=+@-].*")) {
            value = "'" + value;
        }

        value = value.replace("\"", "\"\"");

        return "\"" + value + "\"";
    }

    // Import Students from CSV
    private void importCSV() {

        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setDialogTitle("Select Student CSV File");

        fileChooser.setFileFilter(
                new FileNameExtensionFilter(
                        "CSV Files (*.csv)", "csv"));

        int result = fileChooser.showOpenDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = fileChooser.getSelectedFile();

        try {

            String content = new String(
                    Files.readAllBytes(file.toPath()),
                    StandardCharsets.UTF_8
            );

            List<List<String>> records = parseCSV(content);

            if (records.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "The selected CSV file is empty.");
                return;
            }

            String[] expectedHeaders = {
                    "ID", "Name", "Age", "Gender",
                    "Email", "Course", "Phone"
            };

            List<String> headers = records.get(0);

            if (headers.size() != 7) {
                JOptionPane.showMessageDialog(this,
                        "Invalid CSV format. Please use the exported CSV format.");
                return;
            }

            for (int i = 0; i < expectedHeaders.length; i++) {

                String header = headers.get(i).trim();

                if (!header.equalsIgnoreCase(expectedHeaders[i])) {

                    JOptionPane.showMessageDialog(this,
                            "Invalid CSV column headings.\n"
                                    + "Please select a file exported from this application.");
                    return;
                }
            }

            List<Student> studentsToImport = new ArrayList<>();

            int skipped = 0;

            for (int i = 1; i < records.size(); i++) {

                List<String> row = records.get(i);

                if (row.size() == 1 && row.get(0).trim().isEmpty()) {
                    continue;
                }

                if (row.size() != 7) {
                    skipped++;
                    continue;
                }

                try {

                    String name = row.get(1).trim();
                    int age = Integer.parseInt(row.get(2).trim());
                    String gender = row.get(3).trim();
                    String email = row.get(4).trim();
                    String course = row.get(5).trim();
                    String phone = row.get(6).trim();

                    if (name.isEmpty()
                            || !name.matches("[a-zA-Z ]+")
                            || age < 1 || age > 100
                            || gender.isEmpty()
                            || email.isEmpty()
                            || !email.matches(
                                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
                            || course.isEmpty()
                            || !phone.matches("[0-9]{10}")) {

                        skipped++;
                        continue;
                    }

                    Student student = new Student(
                            0, name, age, gender,
                            email, course, phone
                    );

                    studentsToImport.add(student);

                } catch (NumberFormatException e) {

                    skipped++;
                }
            }

            if (studentsToImport.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "No valid student records found.\n"
                                + "Skipped Rows: " + skipped);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Valid records found: " + studentsToImport.size()
                            + "\nInvalid records: " + skipped
                            + "\n\nDo you want to import these students?",
                    "Confirm CSV Import",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            int imported = dao.importStudents(studentsToImport);

            loadStudents();
            clearFields();

            JOptionPane.showMessageDialog(
                    this,
                    "CSV Import Completed Successfully!\n\n"
                            + "Imported Students: " + imported
                            + "\nSkipped Rows: " + skipped,
                    "Import Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(this,
                    "Unable to read CSV file:\n" + e.getMessage());

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Database import failed. No records were imported.\n"
                            + e.getMessage());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Something went wrong while importing the CSV file:\n"
                            + e.getMessage());
        }
    }

    // Read CSV Content and Handle Quoted Values
    private List<List<String>> parseCSV(String content)
            throws IOException {

        List<List<String>> records = new ArrayList<>();
        List<String> row = new ArrayList<>();

        StringBuilder field = new StringBuilder();

        boolean insideQuotes = false;

        for (int i = 0; i < content.length(); i++) {

            char current = content.charAt(i);

            if (current == '"') {

                if (insideQuotes
                        && i + 1 < content.length()
                        && content.charAt(i + 1) == '"') {

                    field.append('"');
                    i++;

                } else {

                    insideQuotes = !insideQuotes;
                }

            } else if (current == ',' && !insideQuotes) {

                row.add(field.toString());
                field.setLength(0);

            } else if ((current == '\n' || current == '\r')
                    && !insideQuotes) {

                row.add(field.toString());
                field.setLength(0);

                if (!(row.size() == 1 && row.get(0).isEmpty())) {
                    records.add(row);
                }

                row = new ArrayList<>();

                if (current == '\r'
                        && i + 1 < content.length()
                        && content.charAt(i + 1) == '\n') {
                    i++;
                }

            } else {

                field.append(current);
            }
        }

        if (insideQuotes) {
            throw new IOException(
                    "Invalid CSV file: quotation marks are not properly closed.");
        }

        if (field.length() > 0 || !row.isEmpty()) {

            row.add(field.toString());
            records.add(row);
        }

        if (!records.isEmpty() && !records.get(0).isEmpty()) {

            String firstHeader = records.get(0).get(0);

            if (firstHeader.startsWith("\uFEFF")) {
                records.get(0).set(
                        0, firstHeader.substring(1));
            }
        }

        return records;
    }

    // Input Validation
    private Student getStudentFromForm(int id) {

        String name = txtName.getText().trim();
        String ageText = txtAge.getText().trim();
        String gender = txtGender.getText().trim();
        String email = txtEmail.getText().trim();
        String course = txtCourse.getText().trim();
        String phone = txtPhone.getText().trim();

        if (name.isEmpty() || ageText.isEmpty()
                || gender.isEmpty() || email.isEmpty()
                || course.isEmpty() || phone.isEmpty()) {

            throw new IllegalArgumentException(
                    "All fields are required.");
        }

        if (!name.matches("[a-zA-Z ]+")) {

            throw new IllegalArgumentException(
                    "Name must contain only letters.");
        }

        int age;

        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Age must be a valid number.");
        }

        if (age <= 0 || age > 100) {

            throw new IllegalArgumentException(
                    "Age must be between 1 and 100.");
        }

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            throw new IllegalArgumentException(
                    "Enter a valid email address.");
        }

        if (!phone.matches("[0-9]{10}")) {

            throw new IllegalArgumentException(
                    "Phone number must contain exactly 10 digits.");
        }

        return new Student(
                id, name, age, gender, email, course, phone
        );
    }

    // Clear Fields
    private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        txtAge.setText("");
        txtGender.setText("");
        txtEmail.setText("");
        txtCourse.setText("");
        txtPhone.setText("");

        table.clearSelection();
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
        
        