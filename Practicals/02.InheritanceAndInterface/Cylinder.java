import java.util.Scanner;
interface Operation{
    abstract void area();
    abstract void volume();
    double PI=3.142;
}

public class Cylinder implements Operation{
    double radius;
    double height;
    
    Cylinder(double radius,double height){
        this.radius = radius;
        this.height = height;
    }

   public void area(){
        double area = 2*PI*radius*(radius+height);
        System.out.println("Area: "+area);
   }

   public void volume(){
        double volume = PI*radius*radius*height; 
        System.out.println("Volume: "+volume);
   }

    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter radius: ");
        double radius = sc.nextDouble();
        System.out.println("Enter height: ");
        double height = sc.nextDouble();

        Cylinder c = new Cylinder(radius,height);
        c.area();
        c.volume();
    }
}