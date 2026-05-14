class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String msg){
        super(msg);
    }
}
class BankAccount{
    int balance = 5000;
    void withdraw(int amount) throws InsufficientBalanceException{
        if(amount > balance){
            throw new InsufficientBalanceException("Insufficient Balance ");
        }else{
            balance = balance -amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance = " + balance);
        }
    }
    public static void main(String[] args) {
    BankAccount obj = new BankAccount();
    try{
        obj.withdraw(6000);
    }catch(InsufficientBalanceException e){
        System.out.println(e.getMessage());
    }
    }
}