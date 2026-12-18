
import java.math.BigDecimal;

public class Practitioner {

    private String practitionerID;
    private String name;
    private String specialty;

    public Practitioner(String practitionerID, String name, String specialty) {

        if (practitionerID == null || practitionerID.trim().isEmpty()) {
            throw new IllegalArgumentException("Practitioner ID is required.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Practitioner name is required.");
        }

        if (specialty == null || specialty.trim().isEmpty()) {
            throw new IllegalArgumentException("Practitioner specialty is required.");
        }

        this.practitionerID = practitionerID;
        this.name = name;
        this.specialty = specialty;
    }

    public String getPractitionerID() {
        return practitionerID;
    }

    public String getName() {
        return name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public BigDecimal estimateTreatmentCost(TreatmentCourse course) {

        if (course == null) {
            throw new IllegalArgumentException("Treatment course is required.");
        }

        return course.calculateCost();
    }

    public void updateTreatmentCourse(TreatmentCourse course,
                                      int expectedDuration,
                                      BigDecimal estimatedCost) {

        if (course == null) {
            throw new IllegalArgumentException("Treatment course is required.");
        }

        course.updateTreatment(expectedDuration, estimatedCost);
    }

    public void suspendTreatmentCourse(TreatmentCourse course) {

        if (course == null) {
            throw new IllegalArgumentException("Treatment course is required.");
        }

        course.suspendTreatmentCourse();
    }

    public void cancelTreatmentCourse(TreatmentCourse course) {

        if (course == null) {
            throw new IllegalArgumentException("Treatment course is required.");
        }

        course.cancelTreatmentCourse();
    }
}
