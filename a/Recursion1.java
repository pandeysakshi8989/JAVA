import java.lang.*;

// Java Program to implement
// Factorial using recursion
class Java {

    // recursive method
    int fact(int n)
    {
        int result;
        if (n == 1)
            return 1;
        result = fact(n - 1) * n;
        return result;
    }

}

public class Recursion1 {
    
 // Function to return Fibonacci value
    static int Fib(int N)
    {
        if (N == 0 || N == 1)
            return N;
        return Fib(N - 1) + Fib(N - 2);
    }
//print Function.......
static void printFun(int test)
    {
        if (test < 1)
            return;

        else {
            System.out.printf("%d ", test);

            // Statement 2
            printFun(test - 1);

            System.out.printf("%d ", test);
            return;
        }
    }

    // Main function
    public static void main(String[] args)
    
    {   
       
        //Factorial........
        Java f = new Java();
        System.out.println("Factorial of 3 is "
                           + f.fact(3));
        System.out.println("Factorial of 4 is "
                           + f.fact(4));
        System.out.println("Factorial of 5 is "
                           + f.fact(5));

        //Fibonacci series.........
        // Fibonacci of 3
        System.out.println("Fibonacci of " + 3 + " "
                           + Fib(3));
        // Fibonacci of 4
        System.out.println("Fibonacci of " + 4 + " "
                           + Fib(4));
        // Fibonacci of 5
        System.out.println("Fibonacci of " + 5 + " "
                           + Fib(5));

        //print Function........
        int test = 3;
        printFun(test);
    }
}
