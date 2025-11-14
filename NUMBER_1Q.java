
import java.util.Scanner;
import java.io.Console;

public class NUMBER_1Q {
    public static void main(String[] args) {
        // Method 1: Using Scanner class
        System.out.println("=== Using Scanner ===");
        readWithScanner();

        // Method 2: Using newer I/O classes (Console)
        System.out.println("\n=== Using Console ===");
        readWithConsole();
    }

    public static void readWithScanner() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            System.out.print("Enter your age: ");
            int age = scanner.nextInt();

            // Clear the buffer
            scanner.nextLine();

            printGreeting(name, age);
        } catch (Exception e) {
            System.out.println("Error reading input: " + e.getMessage());
        }
    }

    public static void readWithConsole() {
        Console console = System.console();

        if (console == null) {
            System.out.println("Console not available. Using Scanner instead.");
            readWithScanner();
            return;
        }

        try {
            String name = console.readLine("Enter your name: ");
            String ageInput = console.readLine("Enter your age: ");
            int age = Integer.parseInt(ageInput);

            printGreeting(name, age);
        } catch (NumberFormatException e) {
            System.out.println("Invalid age format. Please enter a valid number.");
        } catch (Exception e) {
            System.out.println("Error reading input: " + e.getMessage());
        }
    }

    public static void printGreeting(String name, int age) {
        System.out.printf("Hello, %s! You are %d years old.%n", name, age);

        // Additional personalized message based on age
        if (age < 18) {
            System.out.println("You're still young - enjoy your youth!");
        } else if (age < 30) {
            System.out.println("You're in your prime years!");
        } else if (age < 50) {
            System.out.println("You have great experience!");
        } else {
            System.out.println("You have wisdom that comes with age!");
        }
    }
}