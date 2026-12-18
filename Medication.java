import java.math.BigDecimal;

public class Medication extends TreatmentItem {

    private int quantity;

    public Medication(String itemID, String itemName,
                  BigDecimal itemCost, int quantity) {

    super(itemID, itemName, "Medication", validateCost(itemCost));

    if (quantity <= 0) {
        throw new IllegalArgumentException("Medication quantity must be positive.");
    }

    this.quantity = quantity;
}

private static BigDecimal validateCost(BigDecimal cost) {
    if (cost == null || cost.compareTo(BigDecimal.ZERO) < 0) {
        throw new IllegalArgumentException("Medication cost cannot be negative or null.");
    }
    return cost;
}

    @Override
    public BigDecimal calculateItemCost() {
        return getItemCost().multiply(BigDecimal.valueOf(quantity));
    }
}