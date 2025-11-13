import java.util.Scanner;
abstract class Staff{
    protected int id;
    protected String name;

    Staff(int id,String name){
        this.id=id;
        this.name=name;
    }

    abstract void display();
}

public class OfficeStaff extends Staff{
    String department;
    OfficeStaff(int id,String name,String department){
        super(id,name);
        this.department = department;
    }

    void display(){
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
        System.out.println("Department: "+department);
        System.out.println("\n");
    }

    public static void main(String arg[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter how many members: ");
        int n= sc.nextInt();
        OfficeStaff os[] = new OfficeStaff[n];

        for(int i=0; i<n; i++){
            System.out.println("\nEnter details for member "+(i+1)+": ");

            System.out.println("Enter id: ");
            int id = sc.nextInt();
            
            System.out.println("Enter name: ");
            sc.nextLine();
            String name= sc.nextLine();
            
            System.out.println("Enter department: ");
            String department = sc.nextLine();
            
            os[i] = new OfficeStaff(id,name,department);
        }   

        System.out.println("\n--------------Details:------------- \n"); 
        for(int i=0;i<n;i++){
            System.out.println("Member "+(i+1)+": ");
            os[i].display();
        }
    }

}
