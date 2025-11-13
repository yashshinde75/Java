class thisRectangle{
    double length;
    double breadth;

    thisRectangle(double length,double breadth){
        this.length=length;
        this.breadth=breadth;
    }

    double calc_area(){
        return length*breadth;
    }


    public static void main(String arg[]){
        thisRectangle t = new thisRectangle(2.3,4.2);
        double area = t.calc_area();
        System.out.println("Area of rect1: "+area);

        thisRectangle t2 = new thisRectangle(3.4,5.2);
        area = t2.calc_area();
        System.out.println("Area of rect2: "+area);

        System.out.println("Length "+length+ "Breadth "+breadth);
    }
}