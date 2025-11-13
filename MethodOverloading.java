class MethodOverloading{
    void display(){
        System.out.println("Display with no arguments");
    }

    void display(int a, int b){
        System.out.println("Display with two arguments: "+a+ " and " +b);
    }

    void display(int n, String s, float f){
        System.out.println("Display with three arguments: "+n+ " " +s+ " and " +f);
    }

    public static void main(String arg[]){
        MethodOverloading obj =new MethodOverloading();
        obj.display();
        obj.display(12,34);
        obj.display(12,"Abc",24.4f);
    }
}