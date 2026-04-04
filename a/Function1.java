
public class Function1 {
    // An example method
    public void printMessage() {
        System.out.println("Hello, Champs!");
    }
     public static void D() {
        float d = 40.5f;
        System.out.println("In Method D");
    }

    public static void C() {
        double c = 30.5;
        System.out.println("In Method C");
    }

    public static void B() {
        int b = 20;
        C(); // Calling C
        System.out.println("In Method B");
    }

    public static void A() {
        int a = 10;
        B(); // Calling B
        System.out.println("In Method A");
    }

     void hello() {
     System.out.println("This is a user-defined method.");
    }

    //@Override
    void check(String name) {
        System.out.println(name);
    }

    static void hello1() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {
        
        // Create an instance of the class
        // containing the method
        Function1 obj = new Function1();
        
        // Calling the method
        obj.printMessage(); 

        A(); // Start with function A
        D(); // Then call D

        //Calling a User-Defined Method.......
         Function1 obj1 = new Function1(); // Create object
        obj1.hello();             // Call method

        //Calling an Abstract Method........
         Function1 obj2 = new Function1(); // Subclass object
        obj2.check("Google for Searching");

        //Calling the Predefined Methods........
         Function1 obj3 = new Function1(); // Subclass object
        System.out.println(obj3.hashCode());//Predefined method

        //Calling a Static Method........
        Function1.hello1(); // Call static method directly
    }
}
