/* Write a program to read a text file “sample.txt” and display the contents 
of a file in reverse order and original contents change the case (display in
upper case).*/

import java.io.*;
class SetA01{
    public static void main(String arg[]) throws Exception{
        FileInputStream fis =  new FileInputStream("Sample.txt");

        String str="";
        int ch;

        while((ch=fis.read())!=-1){
            str = str+(char)ch;
        }

        System.out.println(str.toUpperCase());

        StringBuffer sb = new StringBuffer(str);
        System.out.println("\n"+sb.reverse());
    }
}