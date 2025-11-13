import java.io.*;
import java.util.Scanner;

public class SetC01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file or directory name: ");
        String path = sc.nextLine();

        File f = new File(path);

        if (!f.exists()) {
            System.out.println("The given path does not exist!");
            return;
        }

        if (f.isFile()) {
            System.out.println("It is a File");
            System.out.println("File Name: " + f.getName());
            System.out.println("Absolute Path: " + f.getAbsolutePath());
            System.out.println("File Size: " + f.length() + " bytes");
            System.out.println("Readable: " + f.canRead());
            System.out.println("Writable: " + f.canWrite());
            System.out.println("Executable: " + f.canExecute());
        } 
        else if (f.isDirectory()) {
            System.out.println("It is a Directory");

            String[] fileList = f.list();
            System.out.println("\nFiles inside directory:");

            if (fileList != null) {
                for (int i = 0; i < fileList.length; i++) {
                    System.out.println(fileList[i]);
                }
            }

            // Delete all .txt files
            System.out.println("\nDeleting all .txt files...");
            File[] files = f.listFiles();

            if (files != null) {
                for (int i = 0; i < files.length; i++) {
                    File file = files[i];
                    if (file.isFile() && file.getName().endsWith(".txt")) {
                        if (file.delete()) {
                            System.out.println("Deleted: " + file.getName());
                        } else {
                            System.out.println("Failed to delete: " + file.getName());
                        }
                    }
                }
            }
        }
    }
}
