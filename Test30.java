public class Test30 {


    public static void main(String[] args) {

        try {

            int a = 10 / 0;

        } catch (ArithmeticException e) {

            System.out.println("ArithmeticException Class");
            System.out.println("Superclass: RuntimeException");
        }

        catch (RuntimeException e) {

            System.out.println("RuntimeException Class");
        }

        catch (Exception e) {

            System.out.println("Exception Class");
        }

        catch (Throwable e) {

            System.out.println("Throwable Class");
        }
    }
}   

