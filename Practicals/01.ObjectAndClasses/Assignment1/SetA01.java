class SetA01{
    int length,breadth;

    SetA01(int length,int breadth){
        this.length=length;
        this.breadth=breadth;    
    }

    int area(){
        return length*breadth;
    }

    int perimeter(){
        return 2*(length+breadth);
    }

    public static void main(String arg[]){
        SetA01 rect1 = new SetA01(12,23);
        int area = rect1.area();
        int perimeter = rect1.perimeter();
        System.out.println("Rect1: \nArea: "+area+" Perimeter: "+perimeter );
        
        SetA01 rect2 = new SetA01(23,2);
        area = rect2.area();
        perimeter = rect2.perimeter();
        System.out.println("Rect1: \nArea: "+area+" Perimeter: "+perimeter );
    }
}