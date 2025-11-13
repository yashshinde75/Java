class StaticBlock{
    static{
        System.out.println("This is first static block");
    }

    static String str = "static variable";

    static{
        System.out.println("This is second static block and "+str);
    }
 
    public static void main(String arg[]){
        StaticMethod2();
    }

    static{
        StaticMethod1();
        System.out.println("This is third static block");
    }

    static void StaticMethod1(){
        System.out.println("This is static method1");
    }

    static void StaticMethod2(){
        System.out.println("This is static method2");
    }
}