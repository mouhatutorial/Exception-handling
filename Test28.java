

// class ExceptionChaining1 {

//     public static void main(String[] args) {

//         try {

//             ArithmeticException e1 =
//                 new ArithmeticException("Divide by zero");

//             throw new Exception("New Exception", e1);

//         } catch (Exception e) {

//             System.out.println(e);
//         }
//     }
// }



// public class Test28 {
//   class ExceptionChaining2 {

//     public static void main(String[] args) {

//         try {

//             ArithmeticException e1 =
//                 new ArithmeticException("Original Exception");

//             Exception e2 = new Exception("New Exception");

//             e2.initCause(e1);

//             throw e2;

//         } catch (Exception e) {

//             System.out.println("Cause: " + e.getCause());
//         }
//     }
// }  
// }
