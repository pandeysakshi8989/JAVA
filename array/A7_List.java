/*
The List interface in Java extends the Collection interface and is part of the java.util package.
It is used to store ordered collections where duplicates are allowed and elements can be accessed by their index.
Supports bidirectional traversal using ListIterator
 */

import java.util.ArrayList;
import java.util.List;

public class A7_List {
    public static void main(String[] args) {
       // Creating a List of Strings using ArrayList
        List<String> li = new ArrayList<>();

        // Adding elements in List
        li.add("Java");
        li.add("Python");
        li.add("DSA");
        li.add("C++");

        System.out.println("Elements of List are:");

        // Iterating through the list
        for (String s : li) {
            System.out.println(s);
        }
        
        List<String> al = new ArrayList<>();

        // Adding elements to object of List interface Custom elements
        al.add("Geeks");
        al.add("Geeks");
        al.add(1, "For");

        System.out.println(al);

        System.out.println("Initial ArrayList " + al);

        // Setting (updating) element at 1st index using set() method
        al.set(1, "For");

        System.out.println("Updated ArrayList " + al);

    // create a list of integers
        List<Integer> al2 = new ArrayList<>();

        // add some integers to the list
        al2.add(1);
        al2.add(2);
        al2.add(3);
        al2.add(2);

        // use indexOf() to find the first occurrence of an element in the list
        int i = al2.indexOf(2);
      
        System.out.println("First Occurrence of 2 is at Index: "+i);

        // use lastIndexOf() to find the last occurrence of an element in the list
        int l = al2.lastIndexOf(2);
      
        System.out.println("Last Occurrence of 2 is at Index: "+l);

                al.remove("Geeks");
        System.out.println("After the Object Removal "+al);

        // Accessing elements using get() method
        String first = al.get(0);
        System.out.println(first);
        System.out.println(al);

        // Checking if element is present using contains() method
        boolean isPresent = al.contains("Geeks");

        // Printing the result
        System.out.println("Is Geeks present in the list? "+ isPresent);

        // Creating an empty Arraylist of string type
        List<String> al3 = new ArrayList<>();

        // Adding elements to above object of ArrayList
        al3.add("Geeks");
        al3.add("Geeks");

        // Adding element at specified position inside list object
        al3.add(1, "For");

        // Using  for loop for iteration
        for(int j = 0; j < al3.size(); j++) {

            // Using get() method to access particular element
            System.out.print(al3.get(j) + " ");
        }

        // New line for better readability
        System.out.println();

        // Using for-each loop for iteration
        for (String str : al3)
            
            System.out.print(str + " ");
        


    }
}
