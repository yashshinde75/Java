class SetA01{
    int id;
    String name;
    String deptname;
    double salary;
     
    static int count=0;

    SetA01(){
        id=1;
        name="Yash";
        deptname="CS";
        salary=12455;
        count++;
        
    }

    SetA01(int id, String name, String deptname,double salary){
        this.id=id;
        this.name=name;
        this.deptname=deptname;
        this.salary=salary;
        count++;
    }

    static void dispCount(){
        System.out.println("Object created "+count+ " times");
    }

    void dispDetails(){
        System.out.println("\nId: "+id+ "\nName: "+name+ "\nDeptname: "+deptname+ "\nSalary: "+salary);
    }

    public static void main(String arg[]){
        SetA01 obj = new SetA01(345,"Yash","CS",3546576);
        dispCount();

        SetA01 obj2 = new SetA01(334,"Om","IT",9876543);
        dispCount();

        System.out.println("\nEmployee Details: ");
        obj.dispDetails();
        obj2.dispDetails();
    }
}