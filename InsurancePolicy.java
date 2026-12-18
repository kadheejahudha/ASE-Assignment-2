
import java.math.BigDecimal;

public class InsurancePolicy {

    private String policyID;
    private String insurerName;
    private BigDecimal coverageAmount;
    private BigDecimal surcharge;

    public InsurancePolicy(String policyID, String insurerName,
                           BigDecimal coverageAmount, BigDecimal surcharge) {

        if (policyID == null || policyID.trim().isEmpty()) {
            throw new IllegalArgumentException("Policy ID is required.");
        }

        if (insurerName == null || insurerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Insurer name is required.");
        }

        if (coverageAmount == null ||
            coverageAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Coverage amount cannot be negative or null.");
        }

        if (surcharge == null ||
            surcharge.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Surcharge cannot be negative or null.");
        }

        this.policyID = policyID;
        this.insurerName = insurerName;
        this.coverageAmount = coverageAmount;
        this.surcharge = surcharge;
    }

    public BigDecimal calculateCoverage(BigDecimal treatmentCost) {

        if (treatmentCost == null ||
            treatmentCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Treatment cost cannot be negative or null.");
        }

        return treatmentCost.min(coverageAmount);
    }

    public BigDecimal calculateSurcharge() {
        return surcharge;
    }
}
