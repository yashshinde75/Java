import java.util.ArrayList;
import java.util.Scanner;

public class CityArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> cities = new ArrayList<>();

        System.out.print("Enter number of cities: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter city " + (i+1) + ": ");
            cities.add(sc.nextLine());
        }

        System.out.println("Cities in ArrayList: " + cities);

        cities.clear(); // removes all elements
        System.out.println("ArrayList after removing all elements: " + cities);
    }
}
