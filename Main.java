import java.io.*;
import java.util.*;

class Product {
    int id;
    String name;
    int quantity;

    public Product(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public String toString() {
        return id + " | " + name + " | Quantity: " + quantity;
    }
}
class InventoryManager {
    ArrayList<Product> products = new ArrayList<>();
    final String FILE = "data.txt";
// Add product
    public void addProduct(Product p) {
        products.add(p);
        saveToFile();
        System.out.println("Product added!");
    }
// View products
    public void viewProducts() {
        System.out.println("\nInventory:");
        for (Product p : products) {
            System.out.println(p);
        }
    }
// Update stock
    public void updateStock(int id, int qty) {
        for (Product p : products) {
            if (p.id == id) {
                p.quantity = qty;
                saveToFile();
                System.out.println("Stock updated!");
                return;
            }
        }
        System.out.println("Product not found!");
    }
// Simple low stock alert
    public void lowStock() {
        System.out.println("\nLow Stock Items:");
        for (Product p : products) {
            if (p.quantity < 5) {
                System.out.println(p.name + " is low!");
            }
        }
    }
// Save to file
    public void saveToFile() {
        try {
            PrintWriter pw = new PrintWriter(FILE);
            for (Product p : products) {
                pw.println(p.id + "," + p.name + "," + p.quantity);
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }
// Load from file
    public void loadFromFile() {
        try {
            File file = new File(FILE);
            if (!file.exists()) return;

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String[] data = sc.nextLine().split(",");
                products.add(new Product(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2])
                ));
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();
        manager.loadFromFile();

        while (true) {
            System.out.println("\n--- Inventory System ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Stock");
            System.out.println("4. Low Stock Alert");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

        switch (choice) {
         case 1:
            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Quantity: ");
            int qty = sc.nextInt();

            manager.addProduct(new Product(id, name, qty));
                break;

        case 2:
            manager.viewProducts();
                break;

        case 3:
            System.out.print("Enter ID: ");
            int pid = sc.nextInt();

            System.out.print("New Quantity: ");
            int newQty = sc.nextInt();

            manager.updateStock(pid, newQty);
                break;

        case 4:
            manager.lowStock();
                break;

        case 5:
            System.out.println("Exiting...");
                return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}