import java.math.BigDecimal;

public class Operation extends TreatmentItem {

    private BigDecimal surgeonFee;

    public Operation(String itemID, String itemName,
                 BigDecimal itemCost, BigDecimal surgeonFee) {

    super(itemID, itemName, "Operation", validateCost(itemCost));

    if (surgeonFee == null || surgeonFee.compareTo(BigDecimal.ZERO) < 0) {
        throw new IllegalArgumentException("Surgeon fee cannot be negative or null.");
    }

    this.surgeonFee = surgeonFee;
}

private static BigDecimal validateCost(BigDecimal cost) {
    if (cost == null || cost.compareTo(BigDecimal.ZERO) < 0) {
        throw new IllegalArgumentException("Operation cost cannot be negative or null.");
    }
    return cost;
}

    @Override
    public BigDecimal calculateItemCost() {
        return getItemCost().add(surgeonFee);
    }
}