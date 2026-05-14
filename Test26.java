public class Test26 {


    public static void main(String[] args) {

        try {

            int arr[] = {1, 2, 3};

            int a = 10 / 0;

            System.out.println(arr[5]);

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {

            System.out.println("Exception Handled using Multi-Catch");
        }
    }
}  

