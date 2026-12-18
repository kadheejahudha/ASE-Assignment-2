
import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Patient patient = new Patient(
            "P001", "Riya John", "0501234567", "Dubai, UAE"
        );
       
        MedicalRecord record = new MedicalRecord(
        "MR001",
        "No major medical history",
        "No known allergies",
        "Previous consultation"
        );

        patient.setMedicalRecord(record);

        TreatmentCourse course = new TreatmentCourse(
            "TC001",
            LocalDate.now(),
            30,
            new BigDecimal("5000")
        );

        Operation operation = new Operation(
            "TI001", "Minor Surgery",
            new BigDecimal("2000"),
            new BigDecimal("500")
        );

        Consultation consultation = new Consultation(
            "TI002", "Initial Consultation",
            new BigDecimal("300"),
            new BigDecimal("100")
        );

        Medication medication = new Medication(
            "TI003", "Prescribed Medicine",
            new BigDecimal("50"), 2
        );

        course.addTreatmentItem(operation);
        course.addTreatmentItem(consultation);
        course.addTreatmentItem(medication);

        LHMSystem system = new LHMSystem();

        Practitioner practitioner = new Practitioner(
        "PR001", "Dr. Jason", "General Surgery"
        );
        practitioner.updateTreatmentCourse(
       course, 35, new BigDecimal("5500")
        );
        System.out.println("=== LH Medical Treatment System ===");
        System.out.println("Patient: " + patient.getName());
        System.out.println("Medical History: "
        + patient.getMedicalRecord().retrieveHistory());
        System.out.println("Course ID: " + course.getCourseID());
        System.out.println("Estimated Cost: AED " + course.getEstimatedCost());
        System.out.println("Updated Treatment Duration: "
        + course.getExpectedDuration() + " days");
        System.out.println("Calculated Treatment Cost: AED "
        + practitioner.estimateTreatmentCost(course));
        System.out.println("Patient Approved: " + course.isPatientApproved());

        system.approveTreatmentCost(course);

        System.out.println("Patient Approved After Approval: "
        + course.isPatientApproved());

        Payment payment = new Payment(
        "PAY001",
        BigDecimal.ZERO,
        LocalDate.now(),
        "PENDING"
        );

        system.processPayment(payment, course);

        System.out.println("Payment Amount: AED " + payment.calculateTotal());
        System.out.println("Payment Status: " + payment.getPaymentStatus());
       
        InsurancePolicy insurance = new InsurancePolicy(
        "INS001",
        "HealthCare Insurance",
        new BigDecimal("2500"),
        new BigDecimal("100")
);

       BigDecimal coverage = insurance.calculateCoverage(course.calculateCost());

       System.out.println("Insurance Coverage: AED " + coverage);
       System.out.println("Insurance Surcharge: AED "
        + insurance.calculateSurcharge());

        Notification notification = new Notification(
        "N001",
        "Your treatment course has been scheduled.",
        LocalDate.now(),
        "SENT"
);

        course.addNotification(notification);

        System.out.println("\n=== Notifications ===");
        course.sendNotifications();
        practitioner.suspendTreatmentCourse(course);

        System.out.println("Treatment Course Status After Suspension: "
        + course.getStatus());

        practitioner.cancelTreatmentCourse(course);

        System.out.println("Treatment Course Status After Cancellation: "
        + course.getStatus());
    }
    
   }