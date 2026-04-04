//Exception Handling
/*
throw is used inside a method or block to explicitly throw an exception. You create an exception object and use throw to signal that an error has occurred.
Used to manually throw an exception.
Used inside a method.
Can throw only one exception at a time.
Must throw an object of Throwable type (Exception or Error).

throws is used in the method declaration to indicate that a method may throw one or more checked exceptions. It tells the caller of the method to handle the exception.
Used in method signature.
Indicates possible exceptions a method can throw.
Can declare multiple exceptions.
Used mostly for checked exceptions (e.g., IOException).
*/
// Example for throw only
//Example for throws only
//Combination of throws and throw 
//Example of checking if age<18 ...throw exception
import java.util.*;
import java.lang.*;


class InvalidAgeException extends RuntimeException{
    InvalidAgeException(String msg){
        super(msg);
    }
 
}
public class Main{
    static void validateAge (int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Age must be greater or equal to zero");
        }
        System.out.println("Age is elligible for voting");
    }
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try{
            validateAge(age);
        }
        catch (InvalidAgeException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("program finished");
        }

    }}