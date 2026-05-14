import java.io.FileNotFoundException;
import java.io.IOException;

class Parent{
    void show() throws IOException{
        System.out.println("Parent class method");
    }
    }class Child extends Parent{
        void show() throws FileNotFoundException{
            System.out.println("Child class method");
        }
    
        public static void main(String[] args) {
            Child obj = new Child();
            try{
                obj.show();
            }catch(Exception e){
                System.out.println(e);
            }
    }
    
}