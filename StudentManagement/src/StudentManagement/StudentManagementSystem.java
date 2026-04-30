package StudentManagement;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentManagementSystem {
    // Lists to store students, lecturers, and units
    private final List<Student> students;
    private final List<Lecturer> lecturers;
    private final List<Unit> units;

    // Constructor to initialize the system
    public StudentManagementSystem() {
        this.students = new ArrayList<>();
        this.lecturers = new ArrayList<>();
        this.units = new ArrayList<>();
    }

    // Add a student to the system
    public void addStudent(Student student) {
        students.add(student);
    }

    // Delete a student by ID
    public void deleteStudent(String studentID) {
        students.removeIf(student -> student.getStudentID().equals(studentID));
    }

    // Update a student's details by ID
    public void updateStudent(String studentID, String name, String major, double gpa) {
        for (Student student : students) {
            if (student.getStudentID().equals(studentID)) {
                student.setName(name);
                student.setMajor(major);
                student.setGpa(gpa);
                break;
            }
        }
    }

    // Lookup a student by ID
    public Student lookupStudent(String studentID) {
        for (Student student : students) {
            if (student.getStudentID().equals(studentID)) {
                return student;
            }
        }
        return null;
    }

    // Filter students by name
    public List<Student> filterStudentsByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                result.add(student);
            }
        }
        return result;
    }

    // Filter students by major
    public List<Student> filterStudentsByMajor(String major) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getMajor().equalsIgnoreCase(major)) {
                result.add(student);
            }
        }
        return result;
    }

    // Filter students by lecturer
    public List<Student> filterStudentsByLecturer(String lecturerName) {
        List<Student> result = new ArrayList<>();
        for (Unit unit : units) {
            if (unit.getLecturer() != null && unit.getLecturer().getName().equalsIgnoreCase(lecturerName)) {
                result.addAll(unit.getEnrolledStudents());
            }
        }
        return result;
    }

    // Filter students by enrolled unit
    public List<Student> filterStudentsByUnit(String unitCode) {
        List<Student> result = new ArrayList<>();
        for (Unit unit : units) {
            if (unit.getUnitCode().equalsIgnoreCase(unitCode)) {
                result.addAll(unit.getEnrolledStudents());
            }
        }
        return result;
    }

    // Get all students in the system
    public List<Student> getAllStudents() {
        return students;
    }

    // Save students to a CSV file
    public void saveStudentsToCSV(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            // Write the header row
            writer.write("StudentID,Name,Major,GPA,Type,CountryOfOrigin,StateOfResidence,Level\n");

            // Write each student's data
            for (Student student : students) {
                if (student instanceof InternationalStudent intStudent) {
                    writer.write(String.format("%s,%s,%s,%.2f,International,%s,,%s\n",
                            intStudent.getStudentID(), intStudent.getName(), intStudent.getMajor(),
                            intStudent.getGpa(), intStudent.getCountryOfOrigin(), intStudent.getLevel()));
                } else if (student instanceof DomesticStudent domStudent) {
                    writer.write(String.format("%s,%s,%s,%.2f,Domestic,,%s,%s\n",
                            domStudent.getStudentID(), domStudent.getName(), domStudent.getMajor(),
                            domStudent.getGpa(), domStudent.getStateOfResidence(), domStudent.getLevel()));
                }
            }
            System.out.println("Students saved to CSV file: " + filename);
        } catch (IOException e) {
            System.out.println("Error saving students to CSV: " + e.getMessage());
        }
    }

    // Load students from a CSV file
    public void loadStudentsFromCSV(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String studentID = data[0];
                String name = data[1];
                String major = data[2];
                double gpa = Double.parseDouble(data[3]);
                String type = data[4];
                String countryOfOrigin = data[5];
                String stateOfResidence = data[6];
                String level = data[7]; // Level is now at index 7

                if (type.equals("International")) {
                    students.add(new InternationalStudent(studentID, name, major, gpa, countryOfOrigin, level));
                } else if (type.equals("Domestic")) {
                    students.add(new DomesticStudent(studentID, name, major, gpa, stateOfResidence, level));
                }
            }
            System.out.println("Students loaded from CSV file: " + filename);
        } catch (IOException e) {
            System.out.println("Error loading students from CSV: " + e.getMessage());
        }
    }

    // Add a lecturer to the system
    public void addLecturer(Lecturer lecturer) {
        lecturers.add(lecturer);
    }

    // Delete a lecturer by ID
    public void deleteLecturer(String staffID) {
        lecturers.removeIf(lecturer -> lecturer.getStaffID().equals(staffID));
    }

    // Get all lecturers in the system
    public List<Lecturer> getAllLecturers() {
        return lecturers;
    }

    // Save lecturers to a CSV file
    public void saveLecturersToCSV(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("StaffID,Name,Department,UnitsTaught\n");
            for (Lecturer lecturer : lecturers) {
                writer.write(String.format("%s,%s,%s,%s\n",
                        lecturer.getStaffID(), lecturer.getName(), lecturer.getDepartment(),
                        String.join(", ", lecturer.getUnitsTaught().stream().map(Unit::getUnitName).toList())));
            }
            System.out.println("Lecturers saved to CSV file: " + filename);
        } catch (IOException e) {
            System.out.println("Error saving lecturers to CSV: " + e.getMessage());
        }
    }

    // Add a unit to the system
    public void addUnit(Unit unit) {
        units.add(unit);
    }

    // Delete a unit by code
    public void deleteUnit(String unitCode) {
        units.removeIf(unit -> unit.getUnitCode().equals(unitCode));
    }

    // Get all units in the system
    public List<Unit> getAllUnits() {
        return units;
    }

    // Save units to a CSV file
    public void saveUnitsToCSV(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("UnitCode,UnitName,CreditPoints,Lecturer,EnrolledStudents\n");
            for (Unit unit : units) {
                writer.write(String.format("%s,%s,%d,%s,%s\n",
                        unit.getUnitCode(), unit.getUnitName(), unit.getCreditPoints(),
                        unit.getLecturer() != null ? unit.getLecturer().getName() : "None",
                        String.join(", ", unit.getEnrolledStudents().stream().map(Student::getName).toList())));
            }
            System.out.println("Units saved to CSV file: " + filename);
        } catch (IOException e) {
            System.out.println("Error saving units to CSV: " + e.getMessage());
        }
    }

    // Assign a unit to a lecturer
    public boolean assignUnitToLecturer(String lecturerID, String unitCode) {
        for (Lecturer lecturer : lecturers) {
            if (lecturer.getStaffID().equals(lecturerID)) {
                for (Unit unit : units) {
                    if (unit.getUnitCode().equals(unitCode)) {
                        lecturer.addUnit(unit);
                        unit.setLecturer(lecturer);
                        return true;
                    }
                }
                break;
            }
        }
        return false;
    }

    // Enroll a student in a unit
    public boolean enrollStudentInUnit(String studentID, String unitCode) {
        for (Student student : students) {
            if (student.getStudentID().equals(studentID)) {
                for (Unit unit : units) {
                    if (unit.getUnitCode().equals(unitCode)) {
                        unit.enrollStudent(student);
                        return true;
                    }
                }
                break;
            }
        }
        return false;
    }

    // Load lecturers from a CSV file
    public void loadLecturersFromCSV(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String staffID = data[0];
                String name = data[1];
                String department = data[2];
                lecturers.add(new Lecturer(staffID, name, department));
            }
            System.out.println("Lecturers loaded from CSV file: " + filename);
        } catch (IOException e) {
            System.out.println("Error loading lecturers from CSV: " + e.getMessage());
        }
    }

    // Load units from a CSV file
    public void loadUnitsFromCSV(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String unitCode = data[0];
                String unitName = data[1];
                int creditPoints = Integer.parseInt(data[2]);
                units.add(new Unit(unitCode, unitName, creditPoints, null)); // Lecturer is initially null
            }
            System.out.println("Units loaded from CSV file: " + filename);
        } catch (IOException e) {
            System.out.println("Error loading units from CSV: " + e.getMessage());
        }
    }
}