
class InsufficientBalanceException extends RuntimeException { 
    InsufficientBalanceException(String msg) { 
        super(msg); 
    } 
} 
public class MainT { 
    static void withdraw(int balance, int amount) { 
        if (amount > balance) { 
            throw new InsufficientBalanceException("Insufficient balance"); 
        } 
        System.out.println("Withdrawal successful"); 
    } 
 
    public static void main(String[] args) { 
        try{
        withdraw(5000, 7000); 
        }
        catch (InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Program executed ");
        }
    } 
}