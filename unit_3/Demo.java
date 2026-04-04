//Example Without Exception Handling
/*class Demo { 
    public static void main(String[] args) { 
        int a = 10; 
        int b = 0; 
        int c = a / b;   // Runtime error 
        System.out.println(c); 
    } 
}
    */ 
     
/*Exception in thread "main" java.lang.ArithmeticException: / by zero
        at Demo.main(Demo.java:6) */

//Example With Exception Handling
//try -> code that wher we think error could 
//catch
//throw
//throws
//finally
// 
 //Arithmetic Exception <- RunTime Exception <- Exception class
class Demo { 
    public static void main(String[] args) { 
        try { 
            int a = 10; 
            int b = 0; 
            int c = a / b; 
            System.out.println(c); 
        } 
        catch (ArithmeticException e) { 
            System.out.println("Division by zero is not allowed"); 
        } 
        System.out.println("Program continues normally"); 
    } 
} 

/*
Division by zero is not allowed
Program continues normally
*/
