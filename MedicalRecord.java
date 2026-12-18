
public class MedicalRecord {

    private String recordID;
    private String medicalHistory;
    private String allergies;
    private String previousTreatments;

    public MedicalRecord(String recordID, String medicalHistory,
                         String allergies, String previousTreatments) {

        if (recordID == null || recordID.trim().isEmpty()) {
            throw new IllegalArgumentException("Record ID is required.");
        }

        if (medicalHistory == null || medicalHistory.trim().isEmpty()) {
            throw new IllegalArgumentException("Medical history is required.");
        }

        if (allergies == null || allergies.trim().isEmpty()) {
            throw new IllegalArgumentException("Allergy information is required.");
        }

        if (previousTreatments == null || previousTreatments.trim().isEmpty()) {
            throw new IllegalArgumentException("Previous treatment information is required.");
        }

        this.recordID = recordID;
        this.medicalHistory = medicalHistory;
        this.allergies = allergies;
        this.previousTreatments = previousTreatments;
    }

    public String retrieveHistory() {
        return medicalHistory;
    }

    public void updateRecord(String medicalHistory, String allergies,
                             String previousTreatments) {

        if (medicalHistory == null || medicalHistory.trim().isEmpty()
            || allergies == null || allergies.trim().isEmpty()
            || previousTreatments == null || previousTreatments.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Medical record information cannot be empty."
            );
        }

        this.medicalHistory = medicalHistory;
        this.allergies = allergies;
        this.previousTreatments = previousTreatments;
    }
}
