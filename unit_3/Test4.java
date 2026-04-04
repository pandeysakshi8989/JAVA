//Custom Exception with Default Constructor 
class MyException extends Exception { 
    MyException() { 
        super("Custom exception occurred"); 
    } 
} 
 
public class Test4 { 
    public static void main(String[] args) { 
        try { 
            throw new MyException(); 
        } catch (MyException e) { 
            System.out.println(e.getMessage()); 
        } 
    } 
} 