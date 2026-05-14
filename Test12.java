public class Test12 {
void divide(){
    int a = 10/0;
}
void method1(){
    divide();
}
void  method2(){
    try{
        method1();
    }catch(ArithmeticException e){
        System.out.println("Exception handled :"+e);
    }
}
public static void main(String[] args
    
) {
   Test12 obj = new Test12();
   obj.method2(); 
} 
}
