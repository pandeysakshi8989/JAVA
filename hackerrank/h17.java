//Operators - Optimizing Stock Profit from Two Trading Windows
import java.util.Scanner;

class StockProfit {

    public int maxProduct(int l1, int r1, int l2, int r2) {
        int p1 = l1 * l2;
        int p2 = l1 * r2;
        int p3 = r1 * l2;
        int p4 = r1 * r2;

        return Math.max(Math.max(p1, p2), Math.max(p3, p4));
    }
}

public class h17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int l1 = sc.nextInt();
        int r1 = sc.nextInt();
        int l2 = sc.nextInt();
        int r2 = sc.nextInt();

        StockProfit sp = new StockProfit();   // Object creation
        System.out.print(sp.maxProduct(l1, r1, l2, r2));
    }
}
