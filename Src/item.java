import java.util.ArrayList;
import java.util.Scanner;
java
public class Item {
    private String id;
    private String title;
    private String category;
    private int totalStock;
    private int availableStock;

    public Item(String id, String title, String category, int totalStock) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.totalStock = totalStock;
        this.availableStock = totalStock;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public int getTotalStock() { return totalStock; }
    public int getAvailableStock() { return availableStock; }

    public void setAvailableStock(int availableStock) {
        this.availableStock = availableStock;
    }

    public String toCSV() {
        return id + "," + title + "," + category + "," + totalStock + "," + availableStock;
    }
}
public class InventoryManager {
    private ArrayList<Item> items = new ArrayList<>();

    public boolean addItem(String id, String title, String category, int quantity) {
        if (quantity <= 0) {
            System.out.println("Error: Quantity must be greater than 0.");
            return false;
        }
        for (Item item : items) {
            if (item.getId().equalsIgnoreCase(id)) {
                System.out.println("Error: Item ID '" + id + "' already exists.");
                return false;
            }
        }
        items.add(new Item(id, title, category, quantity));
        System.out.println("Item added successfully!");
        return true;
    }

    public void viewAllItems() {
        if (items.isEmpty()) {
            System.out.println("No items in inventory yet.");
            return;
        }
        System.out.println("\n---------------------------------------------------------------------");
        System.out.printf("%-10s %-25s %-15s %-8s %-8s%n", "ID", "Title", "Category", "Total", "Avail");
        System.out.println("---------------------------------------------------------------------");
        for (Item item : items) {
            System.out.printf("%-10s %-25s %-15s %-8d %-8d%n",
                    item.getId(), item.getTitle(), item.getCategory(),
                    item.getTotalStock(), item.getAvailableStock());
        }
        System.out.println("---------------------------------------------------------------------");
    }

    public void searchItem(String keyword) {
        boolean found = false;
        String key = keyword.toLowerCase();
        System.out.println("\nSearch Results for '" + keyword + "':");
        for (Item item : items) {
            if (item.getId().toLowerCase().contains(key) ||
                item.getTitle().toLowerCase().contains(key) ||
                item.getCategory().toLowerCase().contains(key)) {
                System.out.printf("ID: %s | Title: %s | Category: %s | Available: %d/%d%n",
                        item.getId(), item.getTitle(), item.getCategory(),
                        item.getAvailableStock(), item.getTotalStock());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching items found.");
        }
    }
}


public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static InventoryManager manager = new InventoryManager();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== LIBTRACK: LIBRARY & INVENTORY SYSTEM ===");
            System.out.println("1. Add New Book / Item (FR-01)");
            System.out.println("2. View All Inventory (FR-02)");
            System.out.println("3. Search Item (FR-02)");
            System.out.println("0. Exit");
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    System.out.print("Enter Item ID (e.g., B101): ");
                    String id = scanner.nextLine().trim();
                    System.out.print("Enter Title/Name: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Enter Category (e.g., Book, Lab Kit): ");
                    String category = scanner.nextLine().trim();
                    int qty = readInt("Enter Quantity: ");
                    manager.addItem(id, title, category, qty);
                    break;
                case 2:
                    manager.viewAllItems();
                    break;
                case 3:
                    System.out.print("Enter ID, Title, or Category to search: ");
                    String keyword = scanner.nextLine().trim();
                    manager.searchItem(keyword);
                    break;
                case 0:
                    System.out.println("Exiting LibTrack. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Please enter digits only.");
            }
