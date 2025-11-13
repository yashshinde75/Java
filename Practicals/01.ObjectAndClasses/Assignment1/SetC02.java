import java.util.Scanner;

class MatrixOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input matrix size (square matrix)
        System.out.print("Enter the size of the square matrix (n x n): ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        // Input elements
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("matrix[" + i + "][" + j + "]: ");
                matrix[i][j] = sc.nextInt();
            }
        }

        int choice;

        // Menu-driven loop
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Sum of diagonal elements");
            System.out.println("2. Sum of upper diagonal elements");
            System.out.println("3. Sum of lower diagonal elements");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            int sum = 0;

            switch (choice) {
                case 1: // Diagonal elements (main diagonal only)
                    for (int i = 0; i < n; i++) {
                        sum += matrix[i][i];
                    }
                    System.out.println("Sum of diagonal elements: " + sum);
                    break;

                case 2: // Upper diagonal (excluding main diagonal)
                    for (int i = 0; i < n; i++) {
                        for (int j = i + 1; j < n; j++) {
                            sum += matrix[i][j];
                        }
                    }
                    System.out.println("Sum of upper diagonal elements: " + sum);
                    break;

                case 3: // Lower diagonal (excluding main diagonal)
                    for (int i = 1; i < n; i++) {
                        for (int j = 0; j < i; j++) {
                            sum += matrix[i][j];
                        }
                    }
                    System.out.println("Sum of lower diagonal elements: " + sum);
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
