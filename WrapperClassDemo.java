class WrapperClassDemo{
    public static void main(String arg[]){
        
        Integer i = 109;  // Autoboxing
        int j = i;      // Auto-unboxing

        // Integer i=Integer.valueOf(1);  //Unnecessary Boxing
        // int j = i.intValue(); ////Unnecessary Boxing

        
        System.out.println(j);
        System.out.println(Integer.toBinaryString(i));  
        System.out.println(Integer.toBinaryString(j));
    }
}
