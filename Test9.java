public class Test9 {
    static int test(){
        try{
            System.out.println("Try Block");
            return 10;
        }finally{
            System.out.println("Finally Block");
        }
    }
  public static void main(String[] args) {
  System.out.println("Returned Value = " + test());
  }  
}
