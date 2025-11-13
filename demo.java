import java.util.Scanner;
class demo{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int choice=0;
        do{
            System.out.println("1.Factorial of a number");
            System.out.println("2.Volume of a cylinder");
            System.out.println("3.Check Armstrong");
            System.out.println("4.Exit");

            System.out.println("\nEnter your choice: ");
            choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.println("Enter a number: ");
                    int n = sc.nextInt();
                    int fact = 1;
                    for(int i=1;i<=n;i++){
                        fact=fact*i;
                    }
                    System.out.println("Factorial of "+n+" is: "+fact);
                    break;
                
                case 2:
                    System.out.println("pi*r*r*h");
                    break;
                
                case 3:
                    System.out.println("Enter a number: ");
                    int n = sc.nextInt();
                    int length = 
            }
        }while(choice<=4);
    }
}