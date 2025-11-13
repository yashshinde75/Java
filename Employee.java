class Employee{
    int id;
    String name;
    String deptname;
    double salary;
    static int empcount;

    Employee(int id,String name,String deptname,double salary){
        this.id=id;
        this.name=name;
        this.deptname=deptname;
        this.salary=salary;
        empcount++;
    }

    public static void main(String arg[]){
        Employee e1= new Employee(1,"abc","IT",2400);
        
        System.out.println("Employee: "+empcount+" object created");// To access a static variable from the same class, you can use its name directly.
        // The compiler automatically resolves it to Employee.empcount.

        e1.display();
        Yash();  // This is a correct call to a static method from within the same class.
        // The compiler automatically resolves this to Employee.Yash().
    }
    
    void display(){
        System.out.println(id+"\t"+name+"\t"+deptname+"\t"+salary);
    }

    static void Yash(){
        System.out.println("I am Yash");
    }
}