public class Test5 {
public static void main(String[] args) {
String str = "ABC";
try{
    int num = Integer.parseInt(str);
    System.out.println(num);
}catch(NumberFormatException e){
    System.out.println("Invalid Number Format");
}
}    
}
