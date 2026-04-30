package StudentManagement;

// Represents a student in the system
public class Student {
    // Student details
    private final String studentID; // Unique ID for the student
    private String name; // Name of the student
    private String major; // Student's major field of study
    private double gpa; // Student's Grade Point Average

    // Constructor to initialize a Student
    public Student(String studentID, String name, String major, double gpa) {
        this.studentID = studentID;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
    }

    // Getter for student ID
    public String getStudentID() {
        return studentID;
    }

    // Getter and setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and setter for major
    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    // Getter and setter for GPA
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Returns a string representation of the student
    @Override
    public String toString() {
        return "Student ID: " + studentID + ", Name: " + name + ", Major: " + major + ", GPA: " + gpa;
    }
}