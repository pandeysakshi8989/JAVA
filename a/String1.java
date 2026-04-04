import java.lang.*;
public class String1 {

    // Main Function
    public static void main(String args[])
    {

        // creating Java string using a new keyword
        String str = new String("String class");

        System.out.println(str);

        //imputable string.........
        String s = "Sachin";
    
        // concat() method appends the string at the end
        s.concat(" Tendulkar");
    
        // This will print Sachin because strings are immutable objects
        System.out.println(s);

        //concat.....
         String name = "Sachin";
        name = name.concat(" Tendulkar");
        System.out.println(name);

         // Declare String without using new operator........
        String name1 = "Rohit Sharma";

        // Prints the String.
        System.out.println("String name = " + name1);

        // Declare String using new operator
        String newString = new String("Virat Kohli");

        // Prints the String.
        System.out.println("String newString = "+newString);

        // Declaring Strings using String literals..............
        String s1 = "TAT";
        String s2 = "TAT";

        // Declaring Strings using new keyword
        String s3 = new String("TAT");
        String s4 = new String("TAT");

        // Printing all the Strings
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

        // Creating Byte ASCII Array........
        byte ascii[] = { 71, 70, 71 };

      	// Creating String using byte array
        String firstString = new String(ascii);
        System.out.println(firstString);

      	// Creating String using byte array with  Start index to End Index
        String secondString = new String(ascii, 1, 2);
        System.out.println(secondString);

        // Character Array
        char characters[] = { 'G', 'f', 'g' };

      	// Creating new String using Character Array......
        String firstString1 = new String(characters);
      
      	// Creating new String using another String
        String secondString1 = new String(firstString);

        System.out.println(firstString1);
        System.out.println(secondString1);


    }
}