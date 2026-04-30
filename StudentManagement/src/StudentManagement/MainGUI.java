package StudentManagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.List;
import java.util.ArrayList;

public class MainGUI extends JFrame {
    private final StudentManagementSystem system = new StudentManagementSystem();
    private final DefaultTableModel studentTableModel;
    private final DefaultTableModel lecturerTableModel;
    private final DefaultTableModel unitTableModel;
    private final JTable studentTable;
    private final JTable lecturerTable;
    private final JTable unitTable;

    public MainGUI() {
        setTitle("Student Management System");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();

        // Students Tab
        studentTableModel = new DefaultTableModel();
        studentTableModel.addColumn("Student ID");
        studentTableModel.addColumn("Name");
        studentTableModel.addColumn("Major");
        studentTableModel.addColumn("GPA");
        studentTableModel.addColumn("Type");
        studentTableModel.addColumn("Country/State");
        studentTableModel.addColumn("Tuition Fee");
        studentTableModel.addColumn("Student Level");

        studentTable = new JTable(studentTableModel);
        JScrollPane studentScrollPane = new JScrollPane(studentTable);

        JPanel studentPanel = new JPanel(new BorderLayout());
        studentPanel.add(studentScrollPane, BorderLayout.CENTER);

        JPanel studentButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton addStudentButton = new JButton("Add Student");
        JButton deleteStudentButton = new JButton("Delete Student");
        JButton updateStudentButton = new JButton("Update Student");
        JButton lookupStudentButton = new JButton("Lookup Student");
        JButton saveStudentsCSVButton = new JButton("Save Students to CSV");
        JButton loadStudentsCSVButton = new JButton("Load Students from CSV");
        loadStudentsCSVButton.addActionListener(_ -> loadStudentsFromCSV());
        JButton refreshStudentsButton = new JButton("Refresh");
        refreshStudentsButton.addActionListener(_ -> refreshStudentTable());

        studentButtonPanel.add(addStudentButton);
        studentButtonPanel.add(deleteStudentButton);
        studentButtonPanel.add(updateStudentButton);
        studentButtonPanel.add(lookupStudentButton);
        studentButtonPanel.add(saveStudentsCSVButton);
        studentButtonPanel.add(loadStudentsCSVButton);
        studentButtonPanel.add(refreshStudentsButton);

        studentPanel.add(studentButtonPanel, BorderLayout.NORTH);
        tabbedPane.addTab("Students", studentPanel);

        // Lecturers Tab
        lecturerTableModel = new DefaultTableModel();
        lecturerTableModel.addColumn("Staff ID");
        lecturerTableModel.addColumn("Name");
        lecturerTableModel.addColumn("Department");
        lecturerTableModel.addColumn("Units Taught");

        lecturerTable = new JTable(lecturerTableModel);
        JScrollPane lecturerScrollPane = new JScrollPane(lecturerTable);

        JPanel lecturerPanel = new JPanel(new BorderLayout());
        lecturerPanel.add(lecturerScrollPane, BorderLayout.CENTER);

        JPanel lecturerButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton addLecturerButton = new JButton("Add Lecturer");
        JButton deleteLecturerButton = new JButton("Delete Lecturer");
        JButton assignUnitButton = new JButton("Assign Unit to Lecturer");
        JButton saveLecturersCSVButton = new JButton("Save Lecturers to CSV");
        JButton loadLecturersCSVButton = new JButton("Load Lecturers from CSV");
        loadLecturersCSVButton.addActionListener(_ -> loadLecturersFromCSV());
        JButton refreshLecturersButton = new JButton("Refresh");
        refreshLecturersButton.addActionListener(_ -> refreshLecturerTable());

        lecturerButtonPanel.add(addLecturerButton);
        lecturerButtonPanel.add(deleteLecturerButton);
        lecturerButtonPanel.add(assignUnitButton);
        lecturerButtonPanel.add(saveLecturersCSVButton);
        lecturerButtonPanel.add(loadLecturersCSVButton);
        lecturerButtonPanel.add(refreshLecturersButton);

        lecturerPanel.add(lecturerButtonPanel, BorderLayout.NORTH);
        tabbedPane.addTab("Lecturers", lecturerPanel);

        // Units Tab
        unitTableModel = new DefaultTableModel();
        unitTableModel.addColumn("Unit Code");
        unitTableModel.addColumn("Unit Name");
        unitTableModel.addColumn("Credit Points");
        unitTableModel.addColumn("Lecturer");
        unitTableModel.addColumn("Enrolled Students");

        unitTable = new JTable(unitTableModel);
        JScrollPane unitScrollPane = new JScrollPane(unitTable);

        JPanel unitPanel = new JPanel(new BorderLayout());
        unitPanel.add(unitScrollPane, BorderLayout.CENTER);

        JPanel unitButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton addUnitButton = new JButton("Add Unit");
        JButton deleteUnitButton = new JButton("Delete Unit");
        JButton enrollStudentButton = new JButton("Enroll Student in Unit");
        JButton saveUnitsCSVButton = new JButton("Save Units to CSV");
        JButton loadUnitsCSVButton = new JButton("Load Units from CSV");
        loadUnitsCSVButton.addActionListener(_ -> loadUnitsFromCSV());
        JButton refreshUnitsButton = new JButton("Refresh");
        refreshUnitsButton.addActionListener(_ -> refreshUnitTable());

        unitButtonPanel.add(addUnitButton);
        unitButtonPanel.add(deleteUnitButton);
        unitButtonPanel.add(enrollStudentButton);
        unitButtonPanel.add(saveUnitsCSVButton);
        unitButtonPanel.add(loadUnitsCSVButton);
        unitButtonPanel.add(refreshUnitsButton);

        unitPanel.add(unitButtonPanel, BorderLayout.NORTH);
        tabbedPane.addTab("Units", unitPanel);

        // Add tabbed pane to the frame
        add(tabbedPane, BorderLayout.CENTER);

        // Add button event listeners
        addStudentButton.addActionListener(_ -> addStudent());
        deleteStudentButton.addActionListener(_ -> deleteStudent());
        updateStudentButton.addActionListener(_ -> updateStudent());
        lookupStudentButton.addActionListener(_ -> lookupStudent());
        saveStudentsCSVButton.addActionListener(_ -> saveStudentsToCSV());

        addLecturerButton.addActionListener(_ -> addLecturer());
        deleteLecturerButton.addActionListener(_ -> deleteLecturer());
        assignUnitButton.addActionListener(_ -> assignUnitToLecturer());
        saveLecturersCSVButton.addActionListener(_ -> saveLecturersToCSV());

        addUnitButton.addActionListener(_ -> addUnit());
        deleteUnitButton.addActionListener(_ -> deleteUnit());
        enrollStudentButton.addActionListener(_ -> enrollStudentInUnit());
        saveUnitsCSVButton.addActionListener(_ -> saveUnitsToCSV());

        // Refresh tables
        refreshStudentTable();
        refreshLecturerTable();
        refreshUnitTable();
    }

    // Add Student
    private void addStudent() {
        // Ask for Domestic/International first
        JComboBox<String> typeComboBox = new JComboBox<>(new String[]{"Domestic", "International"});
        JPanel typePanel = new JPanel(new GridLayout(1, 2, 10, 10));
        typePanel.add(new JLabel("Type:"));
        typePanel.add(typeComboBox);

        int typeResult = JOptionPane.showConfirmDialog(null, typePanel, "Select Student Type", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (typeResult != JOptionPane.OK_OPTION) {
            return; // Exit if the user cancels
        }

        String type = (String) typeComboBox.getSelectedItem();

        // Show appropriate fields based on type
        JTextField studentIDField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField gpaField = new JTextField();
        JTextField countryStateField = new JTextField();
        JComboBox<String> studentLevelComboBox = new JComboBox<>(new String[]{"Undergraduate", "Graduate"});

        // Dropdown for major with placeholder
        String[] majors = {"IT", "Art", "Childcare", "Business", "Hospitality", "Data Science", "Computer Science"};
        JComboBox<String> majorComboBox = new JComboBox<>(majors);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.add(new JLabel("Student ID:"));
        panel.add(studentIDField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Major:"));
        panel.add(majorComboBox); // Use dropdown for major
        panel.add(new JLabel("GPA:"));
        panel.add(gpaField);

        assert type != null;
        if (type.equals("International")) {
            panel.add(new JLabel("Country of Origin:"));
        } else {
            panel.add(new JLabel("State of Residence:"));
        }
        panel.add(countryStateField);

        panel.add(new JLabel("Level:"));
        panel.add(studentLevelComboBox);

        int result = JOptionPane.showConfirmDialog(null, panel, "Add Student", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String studentID = studentIDField.getText().trim();
                String name = nameField.getText().trim();
                String major = (String) majorComboBox.getSelectedItem(); // Get selected major from dropdown
                String gpaText = gpaField.getText().trim();
                String countryState = countryStateField.getText().trim();
                String level = (String) studentLevelComboBox.getSelectedItem();

                // Validate name (no numbers allowed)
                if (!isValidName(name)) {
                    JOptionPane.showMessageDialog(this, "Invalid name. Names cannot contain numbers.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validate GPA input
                double gpa;
                try {
                    gpa = Double.parseDouble(gpaText); // Try to parse the GPA input
                    if (gpa < 0.0 || gpa > 4.0) { // Check if GPA is within the valid range
                        JOptionPane.showMessageDialog(this, "Invalid GPA. Please enter a number between 0.0 and 4.0.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid GPA. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (studentID.isEmpty() || name.isEmpty() || countryState.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (type.equals("International")) {
                    system.addStudent(new InternationalStudent(studentID, name, major, gpa, countryState, level));
                } else {
                    system.addStudent(new DomesticStudent(studentID, name, major, gpa, countryState, level));
                }

                refreshStudentTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error adding student: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Validation method for names (no numbers allowed)
    public static boolean isValidName(String name) {
        return !name.matches(".*\\d.*");
    }

    // Delete student
    private void deleteStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow >= 0) {
            String studentID = (String) studentTableModel.getValueAt(selectedRow, 0);
            system.deleteStudent(studentID);
            refreshStudentTable();
        } else {
            JOptionPane.showMessageDialog(this, "Please select a student to delete.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Update student
    private void updateStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow >= 0) {
            String studentID = (String) studentTableModel.getValueAt(selectedRow, 0);
            Student student = system.lookupStudent(studentID);

            JTextField nameField = new JTextField(student.getName());
            JTextField majorField = new JTextField(student.getMajor());
            JTextField gpaField = new JTextField(String.valueOf(student.getGpa()));

            JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
            panel.add(new JLabel("Name:"));
            panel.add(nameField);
            panel.add(new JLabel("Major:"));
            panel.add(majorField);
            panel.add(new JLabel("GPA:"));
            panel.add(gpaField);

            int result = JOptionPane.showConfirmDialog(null, panel, "Update Student", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    String name = nameField.getText();
                    String major = majorField.getText();
                    double gpa = Double.parseDouble(gpaField.getText());
                    system.updateStudent(studentID, name, major, gpa);
                    refreshStudentTable();
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Invalid GPA. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a student to update.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Lookup student
    private void lookupStudent() {
        JComboBox<String> lookupComboBox = new JComboBox<>(new String[]{"Student ID", "Name", "Major", "Lecturer", "Unit"});
        JTextField lookupField = new JTextField();

        JPanel panel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.add(new JLabel("Lookup by:"));
        inputPanel.add(lookupComboBox);
        inputPanel.add(new JLabel("Search term:"));
        inputPanel.add(lookupField);

        panel.add(inputPanel, BorderLayout.CENTER);

        int result = JOptionPane.showConfirmDialog(null, panel, "Lookup Student", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String lookupType = (String) lookupComboBox.getSelectedItem();
            String searchTerm = lookupField.getText();

            List<Student> filteredStudents = new ArrayList<>();
            switch (lookupType) {
                case "Student ID":
                    Student student = system.lookupStudent(searchTerm);
                    if (student != null) {
                        filteredStudents.add(student);
                    }
                    break;
                case "Name":
                    filteredStudents = system.filterStudentsByName(searchTerm);
                    break;
                case "Major":
                    filteredStudents = system.filterStudentsByMajor(searchTerm);
                    break;
                case "Lecturer":
                    filteredStudents = system.filterStudentsByLecturer(searchTerm);
                    break;
                case "Unit":
                    filteredStudents = system.filterStudentsByUnit(searchTerm);
                    break;
                case null:
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + lookupType);
            }

            if (filteredStudents.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No students found.", "Information", JOptionPane.INFORMATION_MESSAGE);
            } else {
                refreshStudentTable(filteredStudents);
            }
        }
    }

    // Save students to CSV
    private void saveStudentsToCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Students to CSV");
        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            system.saveStudentsToCSV(fileToSave.getAbsolutePath());
            JOptionPane.showMessageDialog(this, "Students saved to CSV: " + fileToSave.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Load Students from CSV
    private void loadStudentsFromCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Load Students from CSV");
        int userSelection = fileChooser.showOpenDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToLoad = fileChooser.getSelectedFile();
            system.loadStudentsFromCSV(fileToLoad.getAbsolutePath());
            refreshStudentTable();
            JOptionPane.showMessageDialog(this, "Students loaded from CSV: " + fileToLoad.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Add Lecturer
    private void addLecturer() {
        JTextField staffIDField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField departmentField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Staff ID:"));
        panel.add(staffIDField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Department:"));
        panel.add(departmentField);

        int result = JOptionPane.showConfirmDialog(null, panel, "Add Lecturer", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String staffID = staffIDField.getText();
            String name = nameField.getText();
            String department = departmentField.getText();
            system.addLecturer(new Lecturer(staffID, name, department));
            refreshLecturerTable();
            JOptionPane.showMessageDialog(this, "Lecturer added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Delete Lecturer
    private void deleteLecturer() {
        int selectedRow = lecturerTable.getSelectedRow();
        if (selectedRow >= 0) {
            String staffID = (String) lecturerTableModel.getValueAt(selectedRow, 0);
            system.deleteLecturer(staffID);
            refreshLecturerTable();
        } else {
            JOptionPane.showMessageDialog(this, "Please select a lecturer to delete.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Assign Unit to Lecturer
    private void assignUnitToLecturer() {
        JTextField lecturerIDField = new JTextField();
        JTextField unitCodeField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.add(new JLabel("Lecturer ID:"));
        panel.add(lecturerIDField);
        panel.add(new JLabel("Unit Code:"));
        panel.add(unitCodeField);

        int result = JOptionPane.showConfirmDialog(null, panel, "Assign Unit to Lecturer", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String lecturerID = lecturerIDField.getText();
            String unitCode = unitCodeField.getText();
            boolean success = system.assignUnitToLecturer(lecturerID, unitCode);
            if (success) {
                refreshLecturerTable();
                refreshUnitTable();
                JOptionPane.showMessageDialog(this, "Unit assigned to lecturer successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to assign unit. Check if the lecturer ID or unit code is valid.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Save Lecturers to CSV
    private void saveLecturersToCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Lecturers to CSV");
        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            system.saveLecturersToCSV(fileToSave.getAbsolutePath());
            JOptionPane.showMessageDialog(this, "Lecturers saved to CSV: " + fileToSave.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Load Lecturers from CSV
    private void loadLecturersFromCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Load Lecturers from CSV");
        int userSelection = fileChooser.showOpenDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToLoad = fileChooser.getSelectedFile();
            system.loadLecturersFromCSV(fileToLoad.getAbsolutePath());
            refreshLecturerTable();
            JOptionPane.showMessageDialog(this, "Lecturers loaded from CSV: " + fileToLoad.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Add Unit
    private void addUnit() {
        JTextField unitCodeField = new JTextField();
        JTextField unitNameField = new JTextField();
        JTextField creditPointsField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Unit Code:"));
        panel.add(unitCodeField);
        panel.add(new JLabel("Unit Name:"));
        panel.add(unitNameField);
        panel.add(new JLabel("Credit Points:"));
        panel.add(creditPointsField);

        int result = JOptionPane.showConfirmDialog(null, panel, "Add Unit", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String unitCode = unitCodeField.getText();
                String unitName = unitNameField.getText();
                int creditPoints = Integer.parseInt(creditPointsField.getText());
                system.addUnit(new Unit(unitCode, unitName, creditPoints, null)); // Lecturer is initially null
                refreshUnitTable();
                JOptionPane.showMessageDialog(this, "Unit added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid credit points. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Delete Unit
    private void deleteUnit() {
        int selectedRow = unitTable.getSelectedRow();
        if (selectedRow >= 0) {
            String unitCode = (String) unitTableModel.getValueAt(selectedRow, 0);
            system.deleteUnit(unitCode);
            refreshUnitTable();
        } else {
            JOptionPane.showMessageDialog(this, "Please select a unit to delete.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Enroll Student in Unit
    private void enrollStudentInUnit() {
        JTextField studentIDField = new JTextField();
        JTextField unitCodeField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.add(new JLabel("Student ID:"));
        panel.add(studentIDField);
        panel.add(new JLabel("Unit Code:"));
        panel.add(unitCodeField);

        int result = JOptionPane.showConfirmDialog(null, panel, "Enroll Student in Unit", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String studentID = studentIDField.getText();
            String unitCode = unitCodeField.getText();
            boolean success = system.enrollStudentInUnit(studentID, unitCode);
            if (success) {
                refreshUnitTable();
                JOptionPane.showMessageDialog(this, "Student enrolled in unit successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to enroll student. Check if the student ID or unit code is valid.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Save Units to CSV
    private void saveUnitsToCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Units to CSV");
        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            system.saveUnitsToCSV(fileToSave.getAbsolutePath());
            JOptionPane.showMessageDialog(this, "Units saved to CSV: " + fileToSave.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Load Units from CSV
    private void loadUnitsFromCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Load Units from CSV");
        int userSelection = fileChooser.showOpenDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToLoad = fileChooser.getSelectedFile();
            system.loadUnitsFromCSV(fileToLoad.getAbsolutePath());
            refreshUnitTable();
            JOptionPane.showMessageDialog(this, "Units loaded from CSV: " + fileToLoad.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Refresh Student Table
    private void refreshStudentTable() {
        refreshStudentTable(system.getAllStudents());
    }

    private void refreshStudentTable(List<Student> students) {
        studentTableModel.setRowCount(0); // Clear the table
        for (Student student : students) {
            if (student instanceof InternationalStudent intStudent) {
                studentTableModel.addRow(new Object[]{
                        intStudent.getStudentID(),
                        intStudent.getName(),
                        intStudent.getMajor(),
                        intStudent.getGpa(),
                        "International",
                        intStudent.getCountryOfOrigin(),
                        intStudent.calculateTuitionFee(),
                        intStudent.getLevel()
                });
            } else if (student instanceof DomesticStudent domStudent) {
                studentTableModel.addRow(new Object[]{
                        domStudent.getStudentID(),
                        domStudent.getName(),
                        domStudent.getMajor(),
                        domStudent.getGpa(),
                        "Domestic",
                        domStudent.getStateOfResidence(),
                        domStudent.calculateTuitionFee(),
                        domStudent.getLevel()
                });
            }
        }
    }

    // Refresh Lecturer Table
    private void refreshLecturerTable() {
        lecturerTableModel.setRowCount(0); // Clear the table
        for (Lecturer lecturer : system.getAllLecturers()) {
            lecturerTableModel.addRow(new Object[]{
                    lecturer.getStaffID(),
                    lecturer.getName(),
                    lecturer.getDepartment(),
                    String.join(", ", lecturer.getUnitsTaught().stream().map(Unit::getUnitName).toList())
            });
        }
    }

    // Refresh Unit Table
    private void refreshUnitTable() {
        unitTableModel.setRowCount(0); // Clear the table
        for (Unit unit : system.getAllUnits()) {
            unitTableModel.addRow(new Object[]{
                    unit.getUnitCode(),
                    unit.getUnitName(),
                    unit.getCreditPoints(),
                    unit.getLecturer() != null ? unit.getLecturer().getName() : "None",
                    String.join(", ", unit.getEnrolledStudents().stream().map(Student::getName).toList())
            });
        }
    }

    // Main method to run the GUI
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainGUI mainGUI = new MainGUI();
            mainGUI.setVisible(true);
        });
    }
}