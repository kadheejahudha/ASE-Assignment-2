

import java.math.BigDecimal;
import java.time.LocalDate;

public class TreatmentCourseTests {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" LH MEDICAL SYSTEM - UNIT TESTS");
        System.out.println("========================================\n");

        testCalculateTreatmentCost();
        testInvalidTreatmentDuration();
        testNegativeEstimatedCost();
        testInvalidMedicationQuantity();
        testNegativeTreatmentItemCost();
        testEmptyTreatmentCourse();
        testPaymentWithoutApproval();
        testPaymentAfterApproval();
        testCancelledCourseCannotBeCompleted();
        testSuspendedCourseCannotBeCompleted();
        testCompleteApprovedCourse();
        testNullMedicalRecord();
        testCompletedCourseCannotBeCancelled();
        testCompletedCourseCannotBeSuspended();
        testCompletedCourseCannotBeUpdated();
        testCompletedCourseCannotReceiveNewItems();

        // Notification tests
        testNotificationSentSuccessfully();
        testNotificationStatusUpdated();
        testDuplicateNotificationPrevented();

        System.out.println("\n========================================");
        System.out.println("             TEST SUMMARY");
        System.out.println("========================================");
        System.out.println("Tests passed: " + passed);
        System.out.println("Tests failed: " + failed);
        System.out.println("Total tests:  " + (passed + failed));
        System.out.println("========================================");
    }

    public static void testCalculateTreatmentCost() {
        TreatmentCourse course = new TreatmentCourse(
            "TC001", LocalDate.now(), 30, new BigDecimal("3000")
        );
        course.addTreatmentItem(new Operation(
            "TI001", "Minor Surgery", new BigDecimal("2000"), new BigDecimal("500")
        ));
        course.addTreatmentItem(new Consultation(
            "TI002", "Consultation", new BigDecimal("300"), new BigDecimal("100")
        ));
        course.addTreatmentItem(new Medication(
            "TI003", "Medicine", new BigDecimal("50"), 2
        ));
        BigDecimal actual = course.calculateCost();
        check("Test 1: Treatment cost calculation",
            actual.compareTo(new BigDecimal("3000")) == 0);
    }

    public static void testInvalidTreatmentDuration() {
        boolean zeroRejected = expectException(
            IllegalArgumentException.class,
            () -> new TreatmentCourse("TC002", LocalDate.now(), 0, new BigDecimal("1000"))
        );
        boolean negativeRejected = expectException(
            IllegalArgumentException.class,
            () -> new TreatmentCourse("TC003", LocalDate.now(), -5, new BigDecimal("1000"))
        );
        check("Test 2: Invalid treatment duration", zeroRejected && negativeRejected);
    }

    public static void testNegativeEstimatedCost() {
        boolean rejected = expectException(
            IllegalArgumentException.class,
            () -> new TreatmentCourse("TC004", LocalDate.now(), 30, new BigDecimal("-500"))
        );
        check("Test 3: Negative estimated cost", rejected);
    }

    public static void testInvalidMedicationQuantity() {
        boolean rejected = expectException(
            IllegalArgumentException.class,
            () -> new Medication("TI004", "Medicine", new BigDecimal("50"), 0)
        );
        check("Test 4: Invalid medication quantity", rejected);
    }

    public static void testNegativeTreatmentItemCost() {
        boolean rejected = expectException(
            IllegalArgumentException.class,
            () -> new Operation("TI005", "Operation", new BigDecimal("-200"), new BigDecimal("100"))
        );
        check("Test 5: Negative treatment item cost", rejected);
    }

    public static void testEmptyTreatmentCourse() {
        TreatmentCourse course = new TreatmentCourse(
            "TC006", LocalDate.now(), 20, new BigDecimal("1000")
        );
        boolean rejected = expectException(
            IllegalStateException.class,
            () -> course.calculateCost()
        );
        check("Test 6: Empty treatment course", rejected);
    }

    public static void testPaymentWithoutApproval() {
        TreatmentCourse course = createTestCourse("TC007");
        Payment payment = new Payment("PAY007", BigDecimal.ZERO, LocalDate.now(), "PENDING");
        LHMSystem system = new LHMSystem();
        system.processPayment(payment, course);
        check("Test 7: Payment without approval rejected",
            "PENDING".equals(payment.getPaymentStatus()));
    }

    public static void testPaymentAfterApproval() {
        TreatmentCourse course = createTestCourse("TC008");
        course.approveTreatmentCost();
        Payment payment = new Payment("PAY008", BigDecimal.ZERO, LocalDate.now(), "PENDING");
        LHMSystem system = new LHMSystem();
        system.processPayment(payment, course);
        boolean correctStatus = "PAID".equals(payment.getPaymentStatus());
        boolean correctAmount = payment.calculateTotal().compareTo(new BigDecimal("600")) == 0;
        check("Test 8: Payment after approval", correctStatus && correctAmount);
    }

    public static void testCancelledCourseCannotBeCompleted() {
        TreatmentCourse course = createTestCourse("TC009");
        course.cancelTreatmentCourse();
        boolean rejected = expectException(
            IllegalStateException.class,
            () -> course.completeTreatmentCourse()
        );
        check("Test 9: Cancelled course cannot be completed", rejected);
    }

    public static void testSuspendedCourseCannotBeCompleted() {
        TreatmentCourse course = createTestCourse("TC010");
        course.suspendTreatmentCourse();
        boolean rejected = expectException(
            IllegalStateException.class,
            () -> course.completeTreatmentCourse()
        );
        check("Test 10: Suspended course cannot be completed", rejected);
    }

    public static void testCompleteApprovedCourse() {
        TreatmentCourse course = createTestCourse("TC011");
        course.approveTreatmentCost();
        course.completeTreatmentCourse();
        check("Test 11: Approved course completion",
            course.getStatus() == CourseStatus.COMPLETED
            && course.getCompletionDate() != null);
    }

    public static void testNullMedicalRecord() {
        Patient patient = new Patient(
            "P012", "Test Patient", "0500000000", "Dubai, UAE"
        );
        boolean rejected = expectException(
            IllegalArgumentException.class,
            () -> patient.setMedicalRecord(null)
        );
        check("Test 12: Null medical record rejected", rejected);
    }

    public static void testCompletedCourseCannotBeCancelled() {
        TreatmentCourse course = createCompletedCourse("TC013");
        boolean rejected = expectException(
            IllegalStateException.class,
            () -> course.cancelTreatmentCourse()
        );
        check("Test 13: Completed course cannot be cancelled", rejected);
    }

    public static void testCompletedCourseCannotBeSuspended() {
        TreatmentCourse course = createCompletedCourse("TC014");
        boolean rejected = expectException(
            IllegalStateException.class,
            () -> course.suspendTreatmentCourse()
        );
        check("Test 14: Completed course cannot be suspended", rejected);
    }

    public static void testCompletedCourseCannotBeUpdated() {
        TreatmentCourse course = createCompletedCourse("TC015");
        boolean rejected = expectException(
            IllegalStateException.class,
            () -> course.updateTreatment(40, new BigDecimal("2000"))
        );
        check("Test 15: Completed course cannot be updated", rejected);
    }

    public static void testCompletedCourseCannotReceiveNewItems() {
        TreatmentCourse course = createCompletedCourse("TC016");
        boolean rejected = expectException(
            IllegalStateException.class,
            () -> course.addTreatmentItem(
                new Consultation("TI016", "New Consultation",
                    new BigDecimal("200"), new BigDecimal("50"))
            )
        );
        check("Test 16: Completed course cannot receive new items", rejected);
    }

    // Test 17: Notification is sent successfully
    public static void testNotificationSentSuccessfully() {
        Notification notification = createTestNotification("N017");
        notification.sendNotification();

        check("Test 17: Notification sent successfully",
            notification.isSent());
    }

    // Test 18: Notification status changes to SENT
    public static void testNotificationStatusUpdated() {
        Notification notification = createTestNotification("N018");
        notification.sendNotification();

        check("Test 18: Notification status updated",
            "SENT".equals(notification.getStatus()));
    }

    // Test 19: Notification cannot be sent twice
    public static void testDuplicateNotificationPrevented() {
        Notification notification = createTestNotification("N019");

        notification.sendNotification();
        notification.sendNotification();

        check("Test 19: Duplicate notification prevented",
            notification.isSent()
            && "SENT".equals(notification.getStatus()));
    }

    private static Notification createTestNotification(String notificationID) {
        return new Notification(
            notificationID,
            "Your treatment course has been scheduled.",
            LocalDate.now(),
            "PENDING"
        );
    }

    private static TreatmentCourse createTestCourse(String courseID) {
        TreatmentCourse course = new TreatmentCourse(
            courseID, LocalDate.now(), 20, new BigDecimal("1000")
        );
        course.addTreatmentItem(new Consultation(
            "TI_TEST", "Test Consultation",
            new BigDecimal("500"), new BigDecimal("100")
        ));
        return course;
    }

    private static TreatmentCourse createCompletedCourse(String courseID) {
        TreatmentCourse course = createTestCourse(courseID);
        course.approveTreatmentCost();
        course.completeTreatmentCourse();
        return course;
    }

    private static boolean expectException(
        Class<? extends RuntimeException> expected,
        Runnable action
    ) {
        try {
            action.run();
        } catch (RuntimeException exception) {
            return expected.isInstance(exception);
        }
        return false;
    }

    private static void check(String testName, boolean result) {
        if (result) {
            System.out.println("PASS: " + testName);
            passed++;
        } else {
            System.out.println("FAIL: " + testName);
            failed++;
        }
    }
}

