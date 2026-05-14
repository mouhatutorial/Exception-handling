public class Test24 {
 public static void main(String[] args) {
    try{
        int a = 10/0;
    }catch(Exception e){
        System.out.println("General Exception");
    }catch(ArithmeticException e){
        System.out.println("Arithmeti Exception");
    }
 }   
}
