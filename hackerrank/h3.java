//Input & Output - Customer Service System Welcome Screen    
import java.util.Scanner;

class CustomerService {
    
    public void greetUser(String name) {
        System.out.println("Welcome\t" + name);
    }
}

public class h3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine().trim();

        CustomerService service = new CustomerService();   // Object creation
        service.greetUser(name);                            // Method call
    }
}

