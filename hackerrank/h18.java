//Operators - Efficient Task Scheduling for a Delivery System
import java.util.Scanner;

class TaskScheduler {

    public int calculateSum(int n, int k) {
        int totalSum = n * (n + 1) / 2;

        int count = n / k;   // number of multiples of k
        int excludedSum = k * count * (count + 1) / 2;

        return totalSum - excludedSum;
    }
}
public class h18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        TaskScheduler ts = new TaskScheduler();   // Object creation
        System.out.print(ts.calculateSum(n, k));
    }
}
