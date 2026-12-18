import java.math.BigDecimal;

public class Consultation extends TreatmentItem {

    private BigDecimal consultationFee;

    public Consultation(String itemID, String itemName,
                    BigDecimal itemCost, BigDecimal consultationFee) {

    super(itemID, itemName, "Consultation", validateCost(itemCost));

    if (consultationFee == null || consultationFee.compareTo(BigDecimal.ZERO) < 0) {
        throw new IllegalArgumentException("Consultation fee cannot be negative or null.");
    }

    this.consultationFee = consultationFee;
}

private static BigDecimal validateCost(BigDecimal cost) {
    if (cost == null || cost.compareTo(BigDecimal.ZERO) < 0) {
        throw new IllegalArgumentException("Consultation cost cannot be negative or null.");
    }
    return cost;
}

    @Override
    public BigDecimal calculateItemCost() {
        return getItemCost().add(consultationFee);
    }
}