import java.io.*;
import java.util.Scanner;

class SetA03 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Read Details From: ");
        String file1 = sc.nextLine();
        System.out.print("Write Details In: ");
        String file2 = sc.nextLine();

        BufferedReader br = new BufferedReader(new FileReader(file1));
        BufferedWriter bw = new BufferedWriter(new FileWriter(file2, true)); // append mode

        String line;
        while ((line = br.readLine()) != null) {
            bw.write(line);
            bw.newLine(); // write a new line
        }

        bw.write("End of file!"); // add comment at the end
        bw.newLine();

        br.close();
        bw.close();

        System.out.println("File copied successfully with 'End of file!' added.");
    }
}
