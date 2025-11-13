import java.util.Scanner;
class StringProgram{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no of students: ");
        int n=sc.nextInt();
        sc.nextLine();

        String stud[]= new String[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter student name of student"+(i+1)+": ");
            stud[i]=sc.nextLine();
        }

        for(int i=0;i<n;i++){
            System.out.println("Student "+(i+1)+": "+stud[i]);
        }
       
       for(int i=0;i<n;i++){
        for(int j=i+1;j<n;j++){
            if(stud[i].compareTo(stud[j])>0){
                String temp=stud[i];
                stud[i]=stud[j];
                stud[j]=temp;
            }
        }
       }

       System.out.println("\nNames in sorted order: ");
       for(int i=0;i<n;i++){
            System.out.println("Student "+(i+1)+": "+stud[i]);
        }
    }
}