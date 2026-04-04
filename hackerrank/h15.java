//Operators - Printing Job
import java.util.Scanner;

class PrintingJob {

    public int calculateWaitingTime(int n, int x) {
        int printingTime = (n - 1) * 10;
        int arrivalTime = (n - 1) * x;
        int waitingTime = printingTime - arrivalTime;

        return Math.max(waitingTime, 0);
    }
}

public class h15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int x = sc.nextInt();

        PrintingJob job = new PrintingJob();   // Object creation
        System.out.print(job.calculateWaitingTime(n, x));
    }
}