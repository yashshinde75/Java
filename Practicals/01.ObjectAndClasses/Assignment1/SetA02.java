import java.util.Scanner;
class SetA02{
    public static void main(String arg[]){
        int choice=0;
        do{
            Scanner sc= new Scanner(System.in);
            System.out.println("\n1: Calculate the volume of cylinder");
            System.out.println("2: Find the factorial of a given number");
            System.out.println("3: Check the number is armstrong or not");
            System.out.println("4: Exit");
        
            System.out.println("\nEnter your choice: ");
            choice = sc.nextInt();

            switch(choice){
            case 1:
                System.out.println("Enter the radius and height of cylinder respectively: ");
                int r = sc.nextInt();
                int h = sc.nextInt();
                System.out.println("Volume of Cylinder: "+(3.14*r*r*h));
                break;

            case 2:
                System.out.println("Enter a number: ");
                int n= sc.nextInt();
                int fact=1;
                for(int i=1;i<=n;i++){
                    fact = fact*i;
                }
                System.out.println("Factorial: "+fact);
                break;

            case 3:
                System.out.println("Enter a number: ");
                n = sc.nextInt();
                
                int original=n;
                int len= String.valueOf(n).length();
                int result=0;

                while(n>0){
                    int digit=n%10;
                    result = result + (int)Math.pow(digit,len);
                    n=n/10;
                }
                if(original == result){
                    System.out.println("Given number is armstrong");
                }else{
                    System.out.println("Given number not armstrong");
                }

            case 4:
                return;

            default: System.out.println("Please enter a valid choice");
           }
        }while(choice<=4);
    }
}