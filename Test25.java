public class Test25 {
 public static void main(String[] args) {
 try{
    int a = 100/0;
 }catch(ArithmeticException e){
    System.out.println("First Catch");
 }
 
 catch(ArithmeticException e){
 System.out.println("Second Catch");
 }
 }   
}