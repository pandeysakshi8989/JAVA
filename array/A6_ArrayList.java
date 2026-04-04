/*
ArrayList in Java is a resizable array provided in the java.util package.
Unlike normal arrays, its size can grow or shrink dynamically as elements are added or removed.
ArrayList is not thread-safe. 
To make it thread-safe, you must wrap it manually using Collections.synchronizedList().
It implements List Interface which is a sub-interface of Collection Interface.
*/

import java.util.ArrayList;

public class A6_ArrayList {
   public static void main(String[] args) {
      // Creating an ArrayList
      	ArrayList<Integer> a = new ArrayList<Integer>();
      	
      	// Adding Element in ArrayList
      	a.add(1);
      	a.add(2);
      	a.add(3);
      
      	// Printing ArrayList
      	System.out.println(a);
        
         // Creating an Array of string type
        ArrayList<String> al = new ArrayList<>();

        // 1. Adding elements to ArrayList at the end
        al.add("Array");
        al.add("List");

      	System.out.println("Original List : "+al);
      	
      	// Adding Elements at the specific index
        al.add(1, "For");

      	System.out.println("After Adding element at index 1 : "+ al);
      	
      	// 2. Removing Element using index
      	al.remove(0);
      
      	System.out.println("Element removed from index 0 : "+ al);
      	
      	// Removing Element using the value
      	al.remove("For");
      
      	System.out.println("Element Geeks removed : "+ al);
      	
      	// 3. Updating value at index 0
      	al.set(0, "Array");
      
        System.out.println("List after updation of value : "+al);
    
   } 
}
