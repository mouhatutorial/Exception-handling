import java.util.Scanner;

public class Test1 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first number");
    int a = sc.nextInt();
    System.out.println("Enter second number");
    int b = sc.nextInt();
   try{
    int result = a/b;
    System.out.println("result : "+result);
   }catch(ArithmeticException e){
    System.out.println("can not divide zero");
   }
   sc.close();
}
}