package StudentManagement;

import java.util.ArrayList;
import java.util.List;

public class Lecturer {
    // Lecturer details
    private final String staffID; // Unique ID for the lecturer
    private String name; // Name of the lecturer
    private String department; // Department the lecturer belongs to
    private final List<Unit> unitsTaught; // List of units taught by the lecturer

    // Constructor to initialize a Lecturer
    public Lecturer(String staffID, String name, String department) {
        this.staffID = staffID;
        this.name = name;
        this.department = department;
        this.unitsTaught = new ArrayList<>();
    }

    // Getter for staff ID
    public String getStaffID() {
        return staffID;
    }

    // Getter and setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and setter for department
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // Getter for units taught
    public List<Unit> getUnitsTaught() {
        return unitsTaught;
    }

    // Add a unit to the lecturer's list of units taught
    public void addUnit(Unit unit) {
        unitsTaught.add(unit);
    }

    // String representation of Lecturer
    @Override
    public String toString() {
        return "Lecturer ID: " + staffID + ", Name: " + name + ", Department: " + department;
    }
}