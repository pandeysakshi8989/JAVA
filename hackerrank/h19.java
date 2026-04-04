//Operators - Distributed Packaging in a Warehouse
import java.util.Scanner;

class Warehouse {

    public int calculateLeftoverSum(int n, int div) {
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i % div;
        }
        return sum;
    }
}
public class h19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int div = sc.nextInt();

        Warehouse w = new Warehouse();   // Object creation
        System.out.print(w.calculateLeftoverSum(n, div));
    }
}
