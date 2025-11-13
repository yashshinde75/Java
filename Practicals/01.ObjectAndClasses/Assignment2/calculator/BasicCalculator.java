package calculator;
public class BasicCalculator{
    public int add(int a,int b){
        return a+b;
    }

    public int substract(int a,int b){
        return a-b;
    }

    public int multiply(int a,int b){
        return a*b;
    }

    public int divide(int a,int b){
        if(b==0){
                throw new ArithmeticException("Can't divide by zero");
         }else{
                return a/b;
        }
    }
}