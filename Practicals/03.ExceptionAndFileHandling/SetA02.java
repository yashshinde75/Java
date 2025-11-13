import java.io.*;
public class SetA02{
    public static void main(String arg[]) throws Exception{
        FileInputStream fis = new FileInputStream(arg[0]);
        BufferedReader br = new BufferedReader(new InputStreamReader(fis));
        
        String line;
        int count=0;

        while((line= br.readLine())!=null){
            if(line.indexOf(arg[1])!=-1){
                count++;
            }
        }

        System.out.println(arg[1]+ "found " + count +" times");
    }
}