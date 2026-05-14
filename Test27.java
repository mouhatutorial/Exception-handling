
class Test27{

    public static void main(String[] args) {

        try {

            try {

                int a = 10 / 0;

            } catch (ArithmeticException e) {

                System.out.println("Exception Caught");

                // Rethrowing exception
                throw e;
            }

        } catch (ArithmeticException e) {

            System.out.println("Exception Rethrown and Handled");
        }
    }
}