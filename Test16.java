import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Test16 {
  static void readFile()throws IOException{
    FileReader fr = new FileReader("abc.txt");
    System.out.println("File opened successfully");
    fr.close();
  }
  public static void main(String[] args) {
    try{
        readFile();
    }catch(IOException e){
        System.out.println("IOException handled");
    }
  }
}
