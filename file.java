import java.io.*;
public class file {
    public static void main(String[] args) {
        try{
            FileReader File = new FileReader("text.txt");
            System.out.println("File Opened");
        }
        catch(IOException e){
            System.out.println("File not found");
        }
    }
}
