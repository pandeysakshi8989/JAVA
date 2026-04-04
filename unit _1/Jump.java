public class Jump {
   // A simple method that takes two integers as input and
    // returns their sum
    public static int calculateSum(int num1, int num2)
    {
        // Print a message indicating the method has started
        System.out.println("Calculating the sum of " + num1
                           + " and " + num2);
        int sum = num1 + num2;
        System.out.println("The sum is: " + sum);

        // Return the calculated sum
        return sum;

        // Note: Any code after the 'return' statement will
        // not be executed. But "Final" is an exception in
        // the case of try-catch-final block.
        // System.out.println("end"); // error : unreachable
        // statement
    }

    public static void main(String[] args)
    {
        // continue 
        for (int i = 0; i < 5; i++) {
            if (i == 2){
                  System.out.println();
                  // using continue keyword 
                  // to skip the current iteration
                continue;
            }
            System.out.println(i);
        }

        //break
        int n = 10;
        for (int i = 0; i < n; i++) {
            if (i == 4)
                break;
            System.out.println(i);
        }

        // break as goto
        for (int i = 0; i < 3; i++) {
        one : { // label one
        two : { // label two
        three : { // label three
            System.out.println("i=" + i);
            if (i == 0)
                break one; // break to label one
            if (i == 1)
                break two; // break to label two
            if (i == 2)
                break three; // break to label three
        }
            System.out.println("after label three");
        }
            System.out.println("after label two");
        }
            System.out.println("after label one");
        }
        //return
        // Call the calculateSum method
        int result = calculateSum(5, 10);

        // Print the result
        System.out.println("Result: " + result);
    }
    
}   
