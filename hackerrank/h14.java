//Operators - Calculating the Paint Coverage Area for Circular Objects
import java.util.Scanner;

class Circle {
    
    public void calculateArea(int diameter) {
        double radius = diameter / 2.0;
        double area = 3.14 * radius * radius;
        System.out.printf("%.2f", area);
    }
}

public class h14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d = sc.nextInt();

        Circle c = new Circle();     // Object creation
        c.calculateArea(d);          // Method call
    }
}
