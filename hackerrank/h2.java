//Input & Output - Automated Coffee Machine Startup with Repeated Humorous Message
class CoffeeMachine {
    
    public void printMessage() {
        for(int i = 0; i < 3; i++) {
            System.out.println("I need coffee too!!");
        }
    }
}

public class h2 {
    public static void main(String[] args) {
        CoffeeMachine machine = new CoffeeMachine();   // Object creation
        machine.printMessage();                        // Method call
    }
}