/**
 * Demo runner for the Smart Warehouse Grid Locator.
 */
public class Main {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse(3, 3);

        warehouse.placeItem(0, 0, new GridItem("I101", "Laptop", 12));
        warehouse.placeItem(0, 2, new GridItem("I104", "Mouse", 40));
        warehouse.placeItem(1, 2, new GridItem("I102", "Keyboard", 18));
        warehouse.placeItem(2, 1, new GridItem("I103", "Monitor", 7));

        warehouse.displayGrid();

        System.out.println();
        System.out.println("Searching for item ID: I101");
        warehouse.searchItem("I101");

        System.out.println();
        System.out.println("Searching for item ID: I102");
        warehouse.searchItem("I102");

        System.out.println();
        System.out.println("Searching for item ID: I999");
        warehouse.searchItem("I999");
    }
}
