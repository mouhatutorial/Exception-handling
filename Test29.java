  import java.io.*;
public class Test29 {
class CheckedUncheckedDemo {

    public static void main(String[] args) {

        
        try {

            FileReader fr = new FileReader("abc.txt");

        } catch (IOException e) {

            System.out.println("Checked Exception Handled");
        }

      
        try {

            int a = 10 / 0;

        } catch (ArithmeticException e) {

            System.out.println("Unchecked Exception Handled");
        }
    }
}  
}
