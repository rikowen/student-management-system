package StudentManagement;

public class GraduateStudent extends Student implements TuitionFeeCalculator {
    // Fee per credit for graduate students
    private static final double TUITION_FEE_PER_CREDIT = 700;

    // Constructor to initialize a GraduateStudent
    public GraduateStudent(String studentID, String name, String major, double gpa) {
        super(studentID, name, major, gpa);
    }

    // Calculate tuition fee for graduate students
    @Override
    public double calculateTuitionFee() {
        return 9 * TUITION_FEE_PER_CREDIT; // 9 credits per semester
    }
}