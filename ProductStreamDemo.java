import java.util.ArrayList;
import java.util.Scanner;

// Product class
class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

// Main class for stream operations
public class ProductStreamDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create ArrayList of Product objects
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 999.99));
        products.add(new Product("Mouse", 25.50));
        products.add(new Product("Keyboard", 75.00));
        products.add(new Product("Monitor", 299.99));
        products.add(new Product("Headphones", 45.00));
        products.add(new Product("Tablet", 399.99));
        products.add(new Product("Smartphone", 699.99));
        products.add(new Product("Charger", 19.99));

        System.out.print("Enter the minimum price to filter expensive products: ");
        double minPrice = scanner.nextDouble();

        // Use stream to filter and count expensive products
        long expensiveCount = products.stream()
                .filter(product -> product.getPrice() > minPrice)
                .count();

        System.out.println("\nTotal number of products with price greater than $" +
                minPrice + ": " + expensiveCount);

        // Optional: Display the expensive products
        System.out.println("\nExpensive products (price > $" + minPrice + "):");
        products.stream()
                .filter(product -> product.getPrice() > minPrice)
                .forEach(product -> System.out.println("- " + product.getName() +
                        ": $" + product.getPrice()));

        scanner.close();
    }
}