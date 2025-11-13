
class MyNumber{
    private int n;

    MyNumber(){
        n=0;
    }

    MyNumber(int n){
        this.n=n;
    }

    boolean isNegative(){
        if(n<0){
            return true;
        }else{
            return false;
        }
    }

    boolean isPositive(){
        if(n>0){
            return true;
        }else{
            return false;
        }
    }

    boolean isEven(){
        if((n%2==0) && (n!=0)){
            return true;
        }else{
            return false;
        }
    }

    boolean isOdd(){
        if(n%2!=0){
            return true;
        }else{
            return false;
        }
    }

    boolean isZero(){
        if(n==0){
            return true;
        }else{
            return false;
        }
    }

    public static void main(String arg[]){
        int n = Integer.parseInt(arg[0]);
        MyNumber obj = new MyNumber(n);

        System.out.println("Given number is: ");
        System.out.println("Even number: "+obj.isEven());
        System.out.println("Odd number: "+obj.isOdd());
        System.out.println("Positive number: "+obj.isPositive());
        System.out.println("Negative number: "+obj.isNegative());
        System.out.println("Zero : "+obj.isZero());

    }
}