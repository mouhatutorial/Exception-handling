
class InvalidAgeException extends Exception{
    InvalidAgeException(String msg){
        super(msg);
    }
}
class Voting {
static void checkAge(int age) throws InvalidAgeException{
    if(age<18){
        throw new InvalidAgeException("Age less than 18");
    }else{
        System.out.println("Eligible for voting");
    }  
}

public static void main(String[] args) {
    try{
        checkAge(24);
    }catch(InvalidAgeException e){
        System.out.println(e.getMessage());
    }
}
    

}

