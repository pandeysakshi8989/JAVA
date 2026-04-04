     
public class Operators {
    public static void main(String[] args) {
        int a = 10, b = 3;
        
        // Addition
        int sum = a + b;
        
        // Subtraction
        int diff = a - b;
        
        // Multiplication
        int mul = a * b;
        
        // Division
        int div = a / b;
        
        // Modulus
        int mod = a % b;      // Modulus

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + diff);
        System.out.println("Multiplication: " + mul);
        System.out.println("Division: " + div);
        System.out.println("Modulus: " + mod);

        //Unary operators
         // Integer declared
        int c = 10;
        int d = 10;

        // Using unary operators
        System.out.println("Postincrement : " + (c++));
        System.out.println("Preincrement : " + (++c));

        System.out.println("Postdecrement : " + (d--));
        System.out.println("Predecrement : " + (--d));

        //Assignment operators
        int n = 10;
        
        // n = n + 5
        n += 5;  
        System.out.println("After += : " + n);
        
        // n = n * 2
        n *= 2;  
        System.out.println("After *= : " + n);
        
        // n = n - 5
        n -= 5;
        System.out.println("After -= : " + n);
        
        // n = n / 2
        n /= 2;  
        System.out.println("After /= : " + n);
        
        // n = n % 3
        n %= 3;
        System.out.println("After %= : " + n);

        // Comparison operators
        int e = 10;
        int f = 3;
        int g = 5;

        System.out.println("a > b: " + (e > f));
        System.out.println("a < b: " + (e < f));
        System.out.println("a >= b: " + (e >= f));
        System.out.println("a <= b: " + (e <= f));
        System.out.println("a == c: " + (e == g));
        System.out.println("a != c: " + (e != g));

         // Logical operators
        boolean x = true;
        boolean y = false;
      
        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));

        //Ternary operators
        int h = 20;
        int i = 10;
        int j = 30;
        int result;

        // result holds max of three
        // numbers
        result = ((h > i) ? (h > j) ? h : j : (i > j) ? i : j);
        System.out.println("Max of three numbers = "+ result);

        // Bitwise operators
        int k = 0b1010;
        int l = 0b1100;
      
        System.out.println("d & e : " + (k& l));
        System.out.println("d | e : " + (k| l));
        System.out.println("d ^ e : " + (k ^ l));
        System.out.println("~d : " + (~k));
        System.out.println("d << 2 : " + (k << 2));
        System.out.println("e >> 1 : " + (l >> 1));
        System.out.println("e >>> 1 : " + (l >>> 1));

        //instanceof operator
        String str = "Hello";
        System.out.println(str instanceof String); 

        //Object obj = new Integer(10);
        //System.out.println(obj instanceof Integer); 
        //System.out.println(obj instanceof String);  

    }
}
