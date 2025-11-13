class Rectangle{
    double length;
    double breadth;

    void accept(double l,double b){
        length=l;
        breadth=b;
    }

    double calc_area(){
        return length*breadth;
    }

    public static void main(String arg[]){
        Rectangle R1= new Rectangle();
        R1.accept(4.2,2.3);

        double area = R1.calc_area();
        System.out.println("Area of rectangle R1: "+area);

        Rectangle R2= new Rectangle();
        R2.accept(4.3,1.3);

        area = R2.calc_area();
        System.out.println("Area of rectangle R1: "+area);
    }
}
