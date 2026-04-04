//Operators - Geometric progression
import java.util.Scanner;

class GeometricProgression {
    
    public void findNthTerm(double g2, double g3, int n) {
        double r = g3 / g2;
        double g1 = g2 / r;
        double gn = g1 * Math.pow(r, n - 1);
        System.out.printf("%.3f", gn);
    }
}

public class h11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double g2 = sc.nextDouble();
        double g3 = sc.nextDouble();
        int n = sc.nextInt();

        GeometricProgression gp = new GeometricProgression();   // Object creation
        gp.findNthTerm(g2, g3, n);                              // Method call
    }
}

