
import java.lang.*;
public class ThrowExample {
    public static void main(String[] args)
    {
       try {
        int a= 10;
        int b=0;
        int result = a/b;
        System.out.println(result);
        throw new ArithmeticException();
           
       } catch (ArithmeticException e) {
        System.out.println(e.getMessage());
       }
       finally{
        System.out.println("Program executed successfully");
       }
    }
