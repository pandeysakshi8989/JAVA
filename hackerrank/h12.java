//Operators - Ship Rounds
import java.util.Scanner;

class ShipTransport {
    
    public void calculateRounds(int capacity, int people) {
        int rounds = (int) Math.ceil((double) people / capacity);
        System.out.print(rounds);
    }
}

public class h12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int capacity = sc.nextInt();
        int people = sc.nextInt();

        ShipTransport ship = new ShipTransport();   // Object creation
        ship.calculateRounds(capacity, people);
    }
}
