


public class Patient {

    private String patientID;
    private String name;
    private String contactNumber;
    private String address;
    private MedicalRecord medicalRecord;

    public Patient(String patientID, String name,
                   String contactNumber, String address) {

        if (patientID == null || patientID.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient ID is required.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name is required.");
        }

        if (contactNumber == null || contactNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Contact number is required.");
        }

        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient address is required.");
        }

        this.patientID = patientID;
        this.name = name;
        this.contactNumber = contactNumber;
        this.address = address;
    }

    public String getPatientID() {
        return patientID;
    }

    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setMedicalRecord(MedicalRecord medicalRecord) {

        if (medicalRecord == null) {
            throw new IllegalArgumentException(
                "A patient must have a medical record."
            );
        }

        this.medicalRecord = medicalRecord;
    }

    public MedicalRecord getMedicalRecord() {
        return medicalRecord;
    }
}


