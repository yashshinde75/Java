class StaticField{
    double length;  //instance variable
    double breadth;  
    static int rectcount;  //class variable

    StaticField(double length,double breadth){
        this.length = length;
        this.breadth = breadth;
        rectcount++;
    }

    double calc_area(){
        return length*breadth;
    }

    public static void main(String[] arg){
        StaticField s1 = new StaticField(3.4,2.3);
        System.out.println(StaticField.rectcount+ " Oject is created"); //accessed using class name
        double area = s1.calc_area();
        System.out.println("Area of first rectangle is "+area);

        StaticField s2 = new StaticField(2.4,1.2);
        System.out.println(StaticField.rectcount+ " Oject is created");
        area = s2.calc_area();
        System.out.println("Area of first rectangle is "+area); 
    }
}