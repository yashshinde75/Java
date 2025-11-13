class Constructor{
    double length;
    double breadth;
    
    Constructor(double l,double b){
        length=l;
        breadth=b;
    }//parameterized constructor

    double calc_area(){
        return length*breadth;
    }

    public static void main(String arg[]){
        Constructor c1= new Constructor(2.3,4.2); //object c1
        double area=c1.calc_area();
        System.out.println(area);

        Constructor c2= new Constructor(32.4,42.2); //object c1
        System.out.println(c2.calc_area());
    }
}