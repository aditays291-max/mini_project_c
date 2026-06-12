/**
 * Stores items in a 2D grid and provides search/display operations.
 */
public class Warehouse {
    private final GridItem[][] grid;
    private final int rows;
    private final int cols;

    public Warehouse(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("rows and cols must be greater than zero");
        }
        this.rows = rows;
        this.cols = cols;
        this.grid = new GridItem[rows][cols];
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public void placeItem(int row, int col, GridItem item) {
        validatePosition(row, col);
        if (item == null) {
            throw new IllegalArgumentException("item cannot be null");
        }
        grid[row][col] = item;
    }

    public GridItem searchItem(String itemId) {
        if (itemId == null || itemId.trim().isEmpty()) {
            throw new IllegalArgumentException("itemId cannot be blank");
        }

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                GridItem current = grid[row][col];
                if (current != null && current.getItemId().equalsIgnoreCase(itemId.trim())) {
                    System.out.println("Item found at Row: " + row + ", Column: " + col);
                    return current;
                }
            }
        }

        System.out.println("Item not found in warehouse.");
        return null;
    }

    public void displayGrid() {
        System.out.println("Warehouse Grid:");
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                System.out.print("[" + row + "," + col + "] ");
                GridItem item = grid[row][col];
                if (item == null) {
                    System.out.println("Empty");
                } else {
                    System.out.println(item);
                }
            }
        }
    }

    private void validatePosition(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            throw new IndexOutOfBoundsException(
                "Invalid position: (" + row + ", " + col + "). Grid size is " + rows + "x" + cols
            );
        }
    }
}
