
import java.math.BigDecimal;

public abstract class TreatmentItem {

    private String itemID;
    private String itemName;
    private String itemType;
    private BigDecimal itemCost;

    public TreatmentItem(String itemID, String itemName,
                         String itemType, BigDecimal itemCost) {

        if (itemID == null || itemID.trim().isEmpty()) {
            throw new IllegalArgumentException("Treatment item ID is required.");
        }

        if (itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("Treatment item name is required.");
        }

        if (itemType == null || itemType.trim().isEmpty()) {
            throw new IllegalArgumentException("Treatment item type is required.");
        }

        if (itemCost == null || itemCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Treatment item cost cannot be negative or null.");
        }

        this.itemID = itemID;
        this.itemName = itemName;
        this.itemType = itemType;
        this.itemCost = itemCost;
    }

    public String getItemID() {
        return itemID;
    }

    public String getItemName() {
        return itemName;
    }

    public String getItemType() {
        return itemType;
    }

    public BigDecimal getItemCost() {
        return itemCost;
    }

    public abstract BigDecimal calculateItemCost();
}
