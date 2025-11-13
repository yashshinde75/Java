import java.util.Scanner;
class InvalidDateException extends Exception{
    public InvalidDateException(String message){
        super(message);
    }
}


class MyDate{
    int day;
    int month;
    int year;

    MyDate(int day,int month,int year) throws InvalidDateException{
        if(month<1 || month>12){
            throw new InvalidDateException("Invalid Month!! Month must be between 1 to 12");
        }

        int maxDays=31;

        if(month==4 || month==6  || month==9 || month==11){
            maxDays = 30;
        }

        if(month==2){
            if(year%4==0 ||year%400==0 || year%100!=0){
                maxDays=29;
            }
            else{
                maxDays=28;
            }
        }
        
        if(day<1||day>maxDays){
            throw new InvalidDateException("Invalid day for the month");
        }

        this.day= day;
        this.month = month;
        this.year=year;
       }

       void display() {
        System.out.println("Valid Date: " + day + "/" + month + "/" + year);
    }
    }

public class DateException{
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter day: ");
            int d = sc.nextInt();
            System.out.print("Enter month: ");
            int m = sc.nextInt();
            System.out.print("Enter year: ");
            int y = sc.nextInt();

            MyDate date = new MyDate(d, m, y);
            date.display();

        } catch (InvalidDateException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: Please enter valid numbers!");
        }
    }
}