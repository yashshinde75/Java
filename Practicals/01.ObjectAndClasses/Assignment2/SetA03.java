import java.util.Scanner;
class Student{
    int rollno;
    String name;
    double percentage;

    Student(int rollno,String name, double percentage){
        this.rollno=rollno;
        this.name= name;
        this.percentage=percentage;
    }

    void dispDetails(){
        System.out.println("\nRoll No: "+rollno+"\nName: "+name+"\nPercentage: "+percentage);
    }

    static void sortStudents(Student stud[],int n){
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(stud[j].percentage<stud[j+1].percentage){
                    Student temp = stud[j];
                    stud[j]=stud[j+1];
                    stud[j+1]=temp;
                }
            }
        }
    }

    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of students: ");
        int n = sc.nextInt();
        
        Student stud[]= new Student[n];

        for(int i=0;i<n;i++){
            System.out.println("\nEnter details for student "+(i+1)+": ");
            
            System.out.println("Roll No: ");
            int rollno= sc.nextInt();
            sc.nextLine();

            System.out.println("Name: ");
            String name = sc.nextLine();

            System.out.println("Percentage: ");
            double percentage=sc.nextDouble();

            stud[i] = new Student(rollno,name,percentage);
        
        }

        System.out.println("\nBefore Sorting: ");
        for(int i=0;i<n;i++){
            stud[i].dispDetails();
        }

        sortStudents(stud,n);
        System.out.println("\nAfter Sorting: ");
        for(int i=0;i<n;i++){
            stud[i].dispDetails();
        }        

    }
}