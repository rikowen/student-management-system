package StudentManagement;

// Represents an undergraduate student, extending the Student class and implementing TuitionFeeCalculator
public class UndergraduateStudent extends Student implements TuitionFeeCalculator {
    private static final double TUITION_FEE_PER_CREDIT = 500; // Tuition fee per credit point

    // Constructor to initialize an undergraduate student
    public UndergraduateStudent(String studentID, String name, String major, double gpa) {
        super(studentID, name, major, gpa);
    }

    // Calculates the tuition fee for an undergraduate student
    @Override
    public double calculateTuitionFee() {
        // Assuming 12 credit points per semester for undergraduate students
        return 12 * TUITION_FEE_PER_CREDIT;
    }
}