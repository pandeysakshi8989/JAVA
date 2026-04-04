//Custom Unchecked Exception 
//(Extends RuntimeException) 
//Example: Insufficient Balance Exception 
// Custom unchecked exception 
class InsufficientBalanceException extends RuntimeException { 
    InsufficientBalanceException(String msg) { 
        super(msg); 
    } 
} 
public class Test3 { 
    static void withdraw(int balance, int amount) { 
        if (amount > balance) { 
            throw new InsufficientBalanceException("Insufficient balance"); 
        } 
        System.out.println("Withdrawal successful"); 
    } 
 
    public static void main(String[] args) { 
        withdraw(5000, 7000); 
    } 
} 