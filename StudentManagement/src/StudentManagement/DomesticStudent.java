package StudentManagement;

public class DomesticStudent extends Student implements TuitionFeeCalculator {
    // Fee per credit for domestic students
    private static final double TUITION_FEE_PER_CREDIT = 400;

    // Student's state of residence and level (Graduate/Undergraduate)
    private final String stateOfResidence;
    private final String level;

    // Constructor to initialize a DomesticStudent
    public DomesticStudent(String studentID, String name, String major, double gpa, String stateOfResidence, String level) {
        super(studentID, name, major, gpa);
        this.stateOfResidence = stateOfResidence;
        this.level = level;
    }

    // Getter for state of residence
    public String getStateOfResidence() {
        return stateOfResidence;
    }

    // Getter for student level
    public String getLevel() {
        return level;
    }

    // Calculate tuition fee based on level
    @Override
    public double calculateTuitionFee() {
        int credits = level.equals("Graduate") ? 9 : 12; // Credits based on level
        return credits * TUITION_FEE_PER_CREDIT; // Total tuition fee
    }

    // String representation of DomesticStudent
    @Override
    public String toString() {
        return String.format("DomesticStudent{studentID='%s', name='%s', major='%s', gpa=%.2f, stateOfResidence='%s', level='%s'}",
                getStudentID(), getName(), getMajor(), getGpa(), stateOfResidence, level);
    }
}