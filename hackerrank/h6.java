//Input & Output - Gym Membership Registration System
import java.util.Scanner;

class GymMember {
    String name;
    String membership;

    GymMember(String name, String membership) {
        this.name = name;
        this.membership = membership;
    }

    public void displayDetails() {
        System.out.println("Member Name: " + name);
        System.out.println("Selected Membership: " + membership);
    }
}

public class h6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        String membership = sc.nextLine();

        GymMember member = new GymMember(name, membership);   // Object creation
        member.displayDetails();                              // Method call
    }
}
