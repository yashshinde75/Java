// Marker Interface
interface Countable { }

// Product Class implementing marker interface
class Product implements Countable {
    int product_id;
    String product_name;
    double product_cost;
    int product_quantity;

    // Static variable to count objects
    static int objectCount = 0;

    // Default constructor
    Product() {
        this.product_id = 0;
        this.product_name = "Unknown";
        this.product_cost = 0.0;
        this.product_quantity = 0;
        objectCount++;  // increment count whenever object is created
    }

    // Parameterized constructor
    Product(int id, String name, double cost, int quantity) {
        this.product_id = id;
        this.product_name = name;
        this.product_cost = cost;
        this.product_quantity = quantity;
        objectCount++;
    }

    // Method to display product details
    void display() {
        System.out.println("Product ID: " + product_id);
        System.out.println("Product Name: " + product_name);
        System.out.println("Product Cost: " + product_cost);
        System.out.println("Product Quantity: " + product_quantity);
        System.out.println("-------------------------");
    }
}

// Main Class
public class MarkerInterfaceDemo {
    public static void main(String[] args) {
        // Creating objects of Product
        Product p1 = new Product();
        Product p2 = new Product(101, "Laptop", 55000, 5);
        Product p3 = new Product(102, "Mouse", 500, 20);

        // Display details
        System.out.println("--- Product Details ---");
        p1.display();
        p2.display();
        p3.display();

        // Display object count
        System.out.println("Total Product objects created: " + Product.objectCount);
    }
}
