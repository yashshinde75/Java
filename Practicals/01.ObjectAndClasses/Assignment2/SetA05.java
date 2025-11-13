import calculator.BasicCalculator;
import java.util.Scanner;

class SetA05{
    public static void main(String arg[]){
        BasicCalculator c = new BasicCalculator();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Addition: "+c.add(a,b));
        System.out.println("Substraction: "+c.substract(a,b));
        System.out.println("Multiplication : "+c.multiply(a,b));
        System.out.println("Division: "+c.divide(a,b));


    }
}