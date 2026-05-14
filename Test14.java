public class Test14 {
public static void main(String[] args) {
int age = -6;
if(age<0){
    throw new ArithmeticException("Negative value not allowed");
}
System.out.println("Valid age");
}  
}
