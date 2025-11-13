import java.util.Scanner;
class SetA03{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of elements: ");
        int n =sc.nextInt();

        int arr[] = new int[n];
        
        System.out.println("Enter array elements: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Array elements in reverse order: ");
        for(int i=n-1;i>=0;i--){  // //
            System.out.println(arr[i]+" ");
        }
    }
}