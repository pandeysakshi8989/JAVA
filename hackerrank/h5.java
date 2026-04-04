//Input & Output - User Registration System
import java.util.Scanner;

class User {
    int age;
    String name;

    User(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public void displayDetails() {
        System.out.println("User Details:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class h5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        sc.nextLine();              // clear buffer
        String name = sc.nextLine();

        User u = new User(age, name);   // Object creation
        u.displayDetails();             // Method call
    }
}