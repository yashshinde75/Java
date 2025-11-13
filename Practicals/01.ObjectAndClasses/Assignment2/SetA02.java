import java.util.Scanner;
class SetA02{
    public static void main(String arg[]){
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter no.of countries: ");
        int n=sc.nextInt();
        sc.nextLine();

        String countries[]=new String [n];
        System.out.println("Enter country names for ");
        for(int i=0;i<n;i++){
            System.out.println("Country: "+(i+1));
            countries[i]=sc.nextLine(); 
        }

        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(countries[j].compareTo(countries[j+1])<0){
                    String temp = countries[j];
                    countries[j]=countries[j+1];
                    countries[j+1]=temp;
                }
            }
        }

        System.out.println("After Sorting: ");
        for(int i=0;i<n;i++){
            System.out.print(countries[i] +" ");
        }

    }
}