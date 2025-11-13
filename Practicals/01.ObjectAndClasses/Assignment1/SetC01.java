class SetC01{
    public static void main(String arg[]){
        System.out.println("Unsorted Elements: ");

        int numbers[]=new int [arg.length];

        for(int i=0;i<arg.length;i++){
            numbers[i]=Integer.parseInt(arg[i]);
            System.out.print(numbers[i]+" ");
        }


       for(int i=0;i<arg.length-1;i++){
            for(int j=0;j<arg.length-i-1;j++){
                if(numbers[j]>numbers[j+1]){
                    int temp=numbers[i];
                    numbers[i]=numbers[j+1];
                    numbers[j+1]=temp;
                }
            }
        }

        System.out.println("\n\nAfter Sorting Elements: ");
        for(int i=0;i<arg.length;i++){
            System.out.println(numbers[i]);
        }

    }
}