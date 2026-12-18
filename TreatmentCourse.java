
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TreatmentCourse {

    private String courseID;
    private LocalDate startDate;
    private int expectedDuration;
    private BigDecimal estimatedCost;
    private BigDecimal finalCost;
    private LocalDate completionDate;
    private CourseStatus status;
    private boolean patientApproved;

    private List<TreatmentItem> treatmentItems;
    private List<Notification> notifications;

    // Constructor
    public TreatmentCourse(String courseID, LocalDate startDate,
                           int expectedDuration, BigDecimal estimatedCost) {

        if (courseID == null || courseID.trim().isEmpty()) {
            throw new IllegalArgumentException("Course ID is required.");
        }

        if (startDate == null) {
            throw new IllegalArgumentException("Start date is required.");
        }

        if (expectedDuration <= 0) {
            throw new IllegalArgumentException(
                "Expected duration must be positive."
            );
        }

        if (estimatedCost == null ||
            estimatedCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Estimated cost cannot be negative or null."
            );
        }

        this.courseID = courseID;
        this.startDate = startDate;
        this.expectedDuration = expectedDuration;
        this.estimatedCost = estimatedCost;
        this.finalCost = BigDecimal.ZERO;
        this.completionDate = null;
        this.status = CourseStatus.DRAFT;
        this.patientApproved = false;

        this.treatmentItems = new ArrayList<>();
        this.notifications = new ArrayList<>();
    }

    // Getter methods
    public String getCourseID() {
        return courseID;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getExpectedDuration() {
        return expectedDuration;
    }

    public BigDecimal getEstimatedCost() {
        return estimatedCost;
    }

    public BigDecimal getFinalCost() {
        return finalCost;
    }

    public LocalDate getCompletionDate() {
        return completionDate;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public boolean isPatientApproved() {
        return patientApproved;
    }

    // Update treatment details
    public void updateTreatment(int expectedDuration,
                                BigDecimal estimatedCost) {

        if (expectedDuration <= 0) {
            throw new IllegalArgumentException(
                "Expected duration must be positive."
            );
        }

        if (estimatedCost == null ||
            estimatedCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Estimated cost cannot be negative or null."
            );
        }

        if (status == CourseStatus.COMPLETED ||
            status == CourseStatus.CANCELLED) {
            throw new IllegalStateException(
                "A completed or cancelled course cannot be updated."
            );
        }

        this.expectedDuration = expectedDuration;
        this.estimatedCost = estimatedCost;
    }

    // Add treatment item
    public void addTreatmentItem(TreatmentItem item) {

        if (item == null) {
            throw new IllegalArgumentException(
                "Treatment item cannot be null."
            );
        }

        if (status == CourseStatus.COMPLETED ||
            status == CourseStatus.CANCELLED) {
            throw new IllegalStateException(
                "Items cannot be added to a completed or cancelled course."
            );
        }

        treatmentItems.add(item);
    }

    // Add notification
    public void addNotification(Notification notification) {

        if (notification == null) {
            throw new IllegalArgumentException(
                "Notification cannot be null."
            );
        }

        notifications.add(notification);
    }

    // Send notifications
    public void sendNotifications() {

        for (Notification notification : notifications) {
            notification.sendNotification();
        }
    }

    // Calculate total treatment cost
    public BigDecimal calculateCost() {

        if (treatmentItems.isEmpty()) {
            throw new IllegalStateException(
                "A treatment course must contain at least one treatment item."
            );
        }

        BigDecimal totalCost = BigDecimal.ZERO;

        for (TreatmentItem item : treatmentItems) {
            totalCost = totalCost.add(item.calculateItemCost());
        }

        this.finalCost = totalCost;

        return totalCost;
    }

    // Complete treatment course
    public void completeTreatmentCourse() {

        if (status == CourseStatus.CANCELLED ||
            status == CourseStatus.SUSPENDED) {
            throw new IllegalStateException(
                "A suspended or cancelled course cannot be completed."
            );
        }

        if (!patientApproved) {
            System.out.println("Treatment cost has not been approved.");
            return;
        }

        if (treatmentItems.isEmpty()) {
            throw new IllegalStateException(
                "A treatment course must contain treatment items before completion."
            );
        }

        calculateCost();

        this.status = CourseStatus.COMPLETED;
        this.completionDate = LocalDate.now();
    }

    // Cancel treatment course
    public void cancelTreatmentCourse() {

        if (status == CourseStatus.COMPLETED) {
            throw new IllegalStateException(
                "A completed course cannot be cancelled."
            );
        }

        this.status = CourseStatus.CANCELLED;
    }

    // Suspend treatment course
    public void suspendTreatmentCourse() {

        if (status == CourseStatus.COMPLETED ||
            status == CourseStatus.CANCELLED) {
            throw new IllegalStateException(
                "A completed or cancelled course cannot be suspended."
            );
        }

        this.status = CourseStatus.SUSPENDED;
    }

    // Approve treatment cost
    public void approveTreatmentCost() {
        this.patientApproved = true;
    }
}
