public class Test13 {
  void m1(){
    int a = 10/0;
  }  
  void m2(){
    m1();
  }
  void m3(){
    try{
        m2();
    }catch(ArithmeticException e){
        System.out.println("Exception handled in m3()");
    }
  }
  public static void main(String[] args) {
    Test13 obj = new Test13();
    obj.m3();
  }
}
