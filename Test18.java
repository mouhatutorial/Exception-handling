import java.io.FileReader;
import java.io.IOException;

public class Test18 {
public static void main(String[] args) {
    try{
        FileReader fr = new FileReader("data.txt");
        int ch;
        while ((ch = fr.read()) != -1) {
            System.out.println((char)ch);
        }
        fr.close();
    }catch (IOException e){
        System.out.println("Checked Exception Handled");
    }
}
}
