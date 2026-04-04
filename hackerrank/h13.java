//Operators - Canopy Area
import java.util.Scanner;

class Canopy {
    
    public void calculateArea(int d) {
        double area = 3.14 * d * d;
        double decimal = area - Math.floor(area);
        int result;

        if (Math.abs(decimal - 0.5) < 0.000001) {
            result = (int) Math.floor(area);   // special case
        } else {
            result = (int) Math.round(area);   // normal rounding
        }

        System.out.print(result);
    }
}

public class h13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d = sc.nextInt();

        Canopy canopy = new Canopy();
        canopy.calculateArea(d);
    }
}