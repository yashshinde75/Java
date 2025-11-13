import stringop.*;
import java.util.Scanner;
class SetC01{
    public static void main(String arg[]){
        Con conObj = new Con();
        Comp compObj = new Comp();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string: ");
        String s1 = sc.nextLine();
        System.out.println("Enter second string: ");
        String s2 = sc.nextLine();

        conObj.concate(s1,s2);
        compObj.comp(s1,s2);
    }
}