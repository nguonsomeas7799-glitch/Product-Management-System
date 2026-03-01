import java.util.ArrayList;
import java.util.Scanner;

// Product class
class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void display() {
        System.out.println(id + "\t" + name + "\t$" + price);
    }
}

// ProductManager class
class ProductManager {
    ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added successfully!");
    }

    public void showAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products found!");
            return;
        }
        System.out.println("ID\tName\tPrice");
        for (Product p : products) {
            p.display();
        }
    }
}

// Main class
public class ProductProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductManager manager = new ProductManager();
        int choice;

        do {
            System.out.println("\n=== Product Management System ===");
            System.out.println("1. Add Product");
            System.out.println("2. Show Products");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter product price: ");
                    double price = sc.nextDouble();

                    Product product = new Product(id, name, price);
                    manager.addProduct(product);
                    break;

                case 2:
                    manager.showAllProducts();
                    break;

                case 0:
                    System.out.println("Exit program...");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        } while (choice != 0);

        sc.close();
    }
}