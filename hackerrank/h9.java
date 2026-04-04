//Input & Output - Financial Application for Rounding Values
import java.util.Scanner;

class FinancialCalculator {
    
    public void processAmount(double amount) {
        int truncated = (int) amount;
        int roundedUp = (int) Math.ceil(amount);
        int roundedDown = (int) Math.floor(amount);

        System.out.println(truncated);
        System.out.println(roundedUp);
        System.out.println(roundedDown);
    }
}

public class h9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();

        FinancialCalculator calc = new FinancialCalculator();   // Object creation
        calc.processAmount(amount);                              // Method call
    }
}
