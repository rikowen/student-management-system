package StudentManagement;

public class InternationalStudent extends Student implements TuitionFeeCalculator {
    // Fee per credit and additional fee for international students
    private static final double TUITION_FEE_PER_CREDIT = 600;
    private static final double INTERNATIONAL_FEE = 1000;

    // Student's country of origin and level (Graduate/Undergraduate)
    private final String countryOfOrigin;
    private final String level;

    // Constructor to initialize an InternationalStudent
    public InternationalStudent(String studentID, String name, String major, double gpa, String countryOfOrigin, String level) {
        super(studentID, name, major, gpa);
        this.countryOfOrigin = countryOfOrigin;
        this.level = level;
    }

    // Getter for country of origin
    public String getCountryOfOrigin() {
        return countryOfOrigin;
    }

    // Getter for student level
    public String getLevel() {
        return level;
    }

    // Calculate tuition fee based on level
    @Override
    public double calculateTuitionFee() {
        int credits = level.equals("Graduate") ? 9 : 12; // Credits based on level
        return (credits * TUITION_FEE_PER_CREDIT) + INTERNATIONAL_FEE; // Total tuition fee
    }

    // String representation of InternationalStudent
    @Override
    public String toString() {
        return String.format("InternationalStudent{studentID='%s', name='%s', major='%s', gpa=%.2f, countryOfOrigin='%s', level='%s'}",
                getStudentID(), getName(), getMajor(), getGpa(), countryOfOrigin, level);
    }
}