 //Custom Checked Exception 
//(Extends Exception) 
 //Example: Invalid Age Exception 
// Step 1: Create custom exception 
class InvalidAgeException extends Exception { 
    InvalidAgeException(String msg) { 
        super(msg); 
    } 
} 
// Step 2: Use the exception 
public class Test2 { 
    static void validateAge(int age) throws InvalidAgeException { 
        if (age < 18) { 
            throw new InvalidAgeException("Age must be 18 or above"); 
        } 
        System.out.println("Eligible to vote"); 
    } 
 
    public static void main(String[] args) { 
        try { 
            validateAge(16); 
        } catch (InvalidAgeException e) { 
            System.out.println(e.getMessage()); 
        } 
    } 
} 

