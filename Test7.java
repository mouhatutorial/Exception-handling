public class Test7 {
  public static void main(String[] args) {
    try{
        int x = 10/0;
    }catch(ArithmeticException e){
        System.out.println("Catch Block Executed");
    }finally{
     System.out.println("Finally Block Executed");
    }
  }  
}
