class Student{
    int rollno;
    String name;

    Student(int r,String n){
        rollno=r;
        name=n;
    }

    void display(){
        System.out.println(rollno+ "\t" +name);
    }

    public static void main(String arg[]){
        Student stud[] = new Student[5];
        stud[0]= new Student(1,"Yash");
        stud[1]= new Student(2,"Suraj");
        stud[2]= new Student(3,"Tejas");
        stud[3]= new Student(4,"Om");

        for(int i=0;i<5;i++){
            stud[i].display();
        }
    }
}