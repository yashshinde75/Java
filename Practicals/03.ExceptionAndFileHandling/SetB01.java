class SetB01{
    public static void main(String arg[]){
        int sum=0;
       
        for(int i=0;i<arg.length;i++){
            try{
                sum=sum+Integer.parseInt(arg[i]);
            }
            catch(Exception e){
                System.out.print("Invalid integer: "+arg[i]+"\n");
            }
        }
        System.out.println("\nSum: "+sum);
    }
}