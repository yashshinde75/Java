import java.util.Scanner;

class SetB03 {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no. of rows: ");
        int rows = sc.nextInt();

        System.out.println("Enter no. of columns: ");
        int columns = sc.nextInt();

        int m1[][] = new int[rows][columns];
        int m2[][] = new int[rows][columns];
        int result[][] = new int[rows][columns];

        System.out.println("Enter elements for matrix 1: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.println("Enter element for m1[" + i + "][" + j + "] : ");
                m1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements for matrix 2: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.println("Enter element for m2[" + i + "][" + j + "] : ");
                m2[i][j] = sc.nextInt();
            }
        }

        while (true) {
            System.out.println("\n=== Matrix Operations Menu ===");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Transpose of Matrix 1");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < rows; i++) {
                        for (int j = 0; j < columns; j++) {
                            result[i][j] = m1[i][j] + m2[i][j];
                        }
                    }
                    printMatrix(result);
                    break;

                case 2:
                    for (int i = 0; i < rows; i++) {
                        for (int j = 0; j < columns; j++) {
                            result[i][j] = m1[i][j] - m2[i][j];
                        }
                    }
                    printMatrix(result);
                    break;

                case 3:
                    int[][] transpose = new int[columns][rows];
                    for (int i = 0; i < columns; i++) {
                        for (int j = 0; j < rows; j++) {
                            transpose[i][j] = m1[j][i];
                        }
                    }
                    printMatrix(transpose);
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    System.exit(0); // ✅ Proper exit
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }

    static void printMatrix(int matrix[][]) {
        System.out.println("Resulting Matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
