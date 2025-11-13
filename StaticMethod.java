class StaticMethod{
    double length;  //instance variable
    double breadth;  
    static int rectcount;  //class variable

    StaticMethod(double length,double breadth){
        this.length = length;
        this.breadth = breadth;
        rectcount++;
    }

    double calc_area(){
        return length*breadth;
    }

    static void display(){
        System.out.println(rectcount+ " Object Created");
    } //static method //can only access static data members and methods

    public static void main(String[] arg){
        StaticMethod s1 = new StaticMethod(3.4,2.3);
        StaticMethod.display();
        double area = s1.calc_area();
        System.out.println("Area of first rectangle is "+area);

        StaticMethod s2 = new StaticMethod(2.4,1.2);
        StaticMethod.display();
        area = s2.calc_area();
        System.out.println("Area of second rectangle is "+area); 
    }
}