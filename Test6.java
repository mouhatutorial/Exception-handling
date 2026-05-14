public class Test6 {
public static void main(String[] args) {
    try{
        int a = 10/0;
        int arr[] = new int[3];
        arr[5] = 100;
    }catch(ArithmeticException e){
        System.out.println("Arithmetic Exception ");
    }catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Array Index Exception");
    }catch(Exception e){
        System.out.println("General Exception");
    }
}  
}
