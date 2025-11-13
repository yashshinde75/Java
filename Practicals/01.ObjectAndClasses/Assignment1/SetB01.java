import java.util.Date;
import java.text.SimpleDateFormat;
class SetB01{
    public static void main(String arg[]){
        Date d = new Date();
        System.out.println(d);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String str = sdf.format(d);
        System.out.println("Current date: "+str); //01/08/2025

        sdf = new SimpleDateFormat("MM-dd-yyyy");
        str = sdf.format(d);
        System.out.println("Current date: "+str); //08-01-2025

        sdf = new SimpleDateFormat("EEEEE MMMM dd yyyy");
        str = sdf.format(d);
        System.out.println("Current date: "+str); //Friday August 01 2025

        sdf = new SimpleDateFormat("EEE MMMMM d H:m:s:z yyyy");
        str = sdf.format(d);
        System.out.println("Current date and time: "+str); //Fri August 1 19:28:27:IST 2025

        sdf = new SimpleDateFormat("dd/MM/yy H:m:s a");
        str = sdf.format(d);
        System.out.println("Current date and time: "+str); //01/08/25 19:28:27 PM

        sdf = new SimpleDateFormat("HH:mm:ss");
        str = sdf.format(d);
        System.out.println("Current time: "+str); //19:28:27

        sdf = new SimpleDateFormat("ww");
        str = sdf.format(d);
        System.out.println("Current week of year: "+str); //31

        sdf = new SimpleDateFormat("WW");
        str = sdf.format(d);
        System.out.println("Current week of month: "+str); //01

        sdf = new SimpleDateFormat("DDD");
        str = sdf.format(d);
        System.out.println("Current day of year: "+str); //213
    }
}