import java.util.Scanner;

// Abstract class
abstract class Order {
    int id;
    String description;

    // Common methods for all orders
    abstract void accept(Scanner sc);
    abstract void display();
}

// Subclass 1: Purchase Order
class PurchaseOrder extends Order {
    String customerName;

    void accept(Scanner sc) {
        System.out.print("Enter Purchase Order ID: ");
        id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Description: ");
        description = sc.nextLine();
        System.out.print("Enter Customer Name: ");
        customerName = sc.nextLine();
    }

    void display() {
        System.out.println("Purchase Order ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Customer Name: " + customerName);
        System.out.println("---------------------------------");
    }
}

// Subclass 2: Sales Order
class SalesOrder extends Order {
    String vendorName;

    void accept(Scanner sc) {
        System.out.print("Enter Sales Order ID: ");
        id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Description: ");
        description = sc.nextLine();
        System.out.print("Enter Vendor Name: ");
        vendorName = sc.nextLine();
    }

    void display() {
        System.out.println("Sales Order ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Vendor Name: " + vendorName);
        System.out.println("---------------------------------");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Arrays for objects
        PurchaseOrder[] po = new PurchaseOrder[3];
        SalesOrder[] so = new SalesOrder[3];

        System.out.println("\n--- Enter details for 3 Purchase Orders ---");
        for (int i = 0; i < 3; i++) {
            po[i] = new PurchaseOrder();
            po[i].accept(sc);
        }

        System.out.println("\n--- Enter details for 3 Sales Orders ---");
        for (int i = 0; i < 3; i++) {
            so[i] = new SalesOrder();
            so[i].accept(sc);
        }

        System.out.println("\n=== PURCHASE ORDER DETAILS ===");
        for (int i = 0; i < 3; i++) {
            po[i].display();
        }

        System.out.println("\n=== SALES ORDER DETAILS ===");
        for (int i = 0; i < 3; i++) {
            so[i].display();
        }

        sc.close();
    }
}
