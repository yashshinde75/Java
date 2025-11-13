import java.util.Scanner;
import java.util.TreeSet;

public class SortedUniqueIntegers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> numbers = new TreeSet<>(); // Sorted + No duplicates

        System.out.print("Enter number of integers: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter integer " + (i+1) + ": ");
            numbers.add(sc.nextInt());
        }

        System.out.println("Sorted integers without duplicates: " + numbers);
    }
}
