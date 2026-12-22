import java.util.ArrayList;
import java.util.Scanner;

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

