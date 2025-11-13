import java.util.Scanner;
class Students{
    int rollno;
    String name;

    Students(int r,String sn){
        rollno=r;
        name=sn;
    }

    void display(){
        System.out.println(rollno+ "\t" +name);
    }

    public static void main(String arg[]){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter no. of students: ");
        int n = input.nextInt();
        Students stud[]=new Students[n];

        System.out.println("Enter student details:");
        for(int i=0;i<n;i++){
            System.out.println("Stud"+(i+1));

            System.out.println("Enter Rollno: ");
            int r = input.nextInt();
            
            System.out.println("Enter Name: ");
            input.nextLine();
            String sn = input.nextLine();
            
            System.out.println("\n");
            stud[i]= new Students(r,sn);
        }
        System.out.println("\n");
        for(int i=0;i<n;i++){
            stud[i].display();
        }

    }
}