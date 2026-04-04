//Example using all keywords 
class Test_1 { 
    static void divide(int a, int b) throws ArithmeticException { 
        if (b == 0) 
            throw new ArithmeticException("Division by zero"); 
        System.out.println(a / b); 
    } 
 
    public static void main(String[] args) { 
        try { 
            divide(10, 10); 
        } catch (ArithmeticException e) { 
            System.out.println(e.getMessage()); 
        } finally { 
            System.out.println("Execution completed"); 
        } 
    } 
} 
