import java.util.Scanner;

public class SetA04{
    public static void main(String[] args) {
        // Create a Scanner object to take user input
        Scanner scanner = new Scanner(System.in);

        // Prompt user for the full name (first, middle, last)
        System.out.println("Enter your full name (first name, middle name, last name):");
        String fullName = scanner.nextLine();

        // Split the input into parts using space as the delimiter
        String[] nameParts = fullName.split(" ");

        if (nameParts.length != 3) {
            System.out.println("Please enter a name with three parts: first, middle, and last.");
        } else {
            // Extract first, middle, and last names
            String firstName = nameParts[0];
            String middleName = nameParts[1];
            String lastName = nameParts[2];

            // Capitalize the first letter of the middle name
            middleName = middleName.substring(0, 1).toUpperCase() + middleName.substring(1).toLowerCase();

            // Print the name in the desired format: last, first, middle
            System.out.println("Formatted name: " + lastName + ", " + firstName + " " + middleName);
        }

        // Close the scanner
        scanner.close();
    }
}
