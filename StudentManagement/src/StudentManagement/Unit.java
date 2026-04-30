package StudentManagement;

import java.util.ArrayList;
import java.util.List;

// Represents a unit (course) in the student management system
public class Unit {
    private String unitCode; // Unique code for the unit
    private String unitName; // Name of the unit
    private int creditPoints; // Credit points for the unit
    private final List<Student> enrolledStudents; // List of students enrolled in the unit
    private Lecturer lecturer; // Lecturer responsible for the unit

    // Constructor to initialize a unit
    public Unit(String unitCode, String unitName, int creditPoints, Lecturer lecturer) {
        this.unitCode = unitCode;
        this.unitName = unitName;
        this.creditPoints = creditPoints;
        this.lecturer = lecturer;
        this.enrolledStudents = new ArrayList<>();
    }

    // Getters and Setters
    public String getUnitCode() {
        return unitCode;
    }

    public void setUnitCode(String unitCode) {
        this.unitCode = unitCode;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public int getCreditPoints() {
        return creditPoints;
    }

    public void setCreditPoints(int creditPoints) {
        this.creditPoints = creditPoints;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }

    // Enrolls a student in the unit
    public void enrollStudent(Student student) {
        enrolledStudents.add(student);
    }

    // Returns a string representation of the unit
    @Override
    public String toString() {
        return "Unit Code: " + unitCode + ", Unit Name: " + unitName + ", Credit Points: " + creditPoints;
    }
}