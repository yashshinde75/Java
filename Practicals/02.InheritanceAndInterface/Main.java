import java.util.Scanner;

// Functional Interface (has only one abstract method)
@FunctionalInterface
interface CubeFinder {
    double cube(double n);
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        double num = sc.nextDouble();

        // Using Lambda Expression to define cube() method
        CubeFinder c = (n) -> n * n * n;

        double result = c.cube(num);

        System.out.println("Cube of " + num + " is: " + result);

        sc.close();
    }
}
