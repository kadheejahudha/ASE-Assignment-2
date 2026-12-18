
import java.math.BigDecimal;

public class LHMSystem {

    public void manageTreatmentCourse() {
        System.out.println("Managing treatment course...");
    }

    public BigDecimal estimateTreatmentCost(TreatmentCourse course) {

        if (course == null) {
            throw new IllegalArgumentException("Treatment course is required.");
        }

        return course.calculateCost();
    }

    public void processPayment(Payment payment, TreatmentCourse course) {

        if (payment == null || course == null) {
            throw new IllegalArgumentException(
                "Payment and treatment course are required."
            );
        }

        if (!course.isPatientApproved()) {
            System.out.println(
                "Payment cannot be processed. Patient approval required."
            );
            return;
        }

        payment.setAmount(course.calculateCost());
        payment.processPayment();

        System.out.println("Payment processed successfully.");
    }

    public void completeTreatmentCourse(TreatmentCourse course) {

        if (course == null) {
            throw new IllegalArgumentException("Treatment course is required.");
        }

        course.completeTreatmentCourse();
    }

    public void cancelTreatmentCourse(TreatmentCourse course) {

        if (course == null) {
            throw new IllegalArgumentException("Treatment course is required.");
        }

        course.cancelTreatmentCourse();
    }

    public void approveTreatmentCost(TreatmentCourse course) {

        if (course == null) {
            throw new IllegalArgumentException("Treatment course is required.");
        }

        course.approveTreatmentCost();
    }
}
