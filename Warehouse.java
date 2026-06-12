/**
 * Represents a single inventory item stored in the warehouse grid.
 */
public class GridItem {
    private final String itemId;
    private final String itemName;
    private final int quantity;

    public GridItem(String itemId, String itemName, int quantity) {
        if (itemId == null || itemId.trim().isEmpty()) {
            throw new IllegalArgumentException("itemId cannot be blank");
        }
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("itemName cannot be blank");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("quantity cannot be negative");
        }
        this.itemId = itemId.trim();
        this.itemName = itemName.trim();
        this.quantity = quantity;
    }

    public String getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return itemId + " | " + itemName + " | Qty: " + quantity;
    }
}
