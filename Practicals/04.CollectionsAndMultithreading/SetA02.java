import java.util.ArrayList;
import java.util.Scanner;

public class CityArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> friends = new LinkedList<>();

        System.out.print("Enter number of friends: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter friend " + (i+1) + ": ");
            friends.add(sc.nextLine());
        }

        System.out.println("Friends in LinkedList: " + friends);
    }
}
