/*
The for-each loop in Java (introduced in Java 5) provides a simple, readable way to iterate over arrays and collections without using indexes.
*/
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class A9_ForEach {
    static int findMax(int[] arr) {
        int maximum = arr[0];

        for (int value : arr) {
            if (value > maximum) {
                maximum = value;
            }
        }
        return maximum;
    }
    public static void main(String[] args) {

        int[] marks = {125, 132, 95, 116, 110};
        int max = findMax(marks);

        System.out.println(max);
    

    List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(5);
        list.add(7);
        list.add(9);

        int max1 = Integer.MIN_VALUE;

        for (int num : list) {
            if (num > max1) {
                max1 = num;
            }
        }

        System.out.println("List of Integers: " + list);
        System.out.println("Maximum element: " + max1);

         // Get the Array
        int intArr[] = { 10, 20, 15, 22, 35 };

        // To convert the elements as List
        System.out.println("Integer Array as List: "
                           + Arrays.asList(intArr));
        /*
        When asList() is used with primitive arrays, it shows the memory reference of the array instead of the list contents. This happens because the asList() method returns a fixed-size list backed by the original array, and for primitive types like int[], it treats the array as an object, not as a list of values.
        */

        //Binary Search
        Arrays.sort(intArr);

        int intKey = 22;

        // Print the key and corresponding index
        System.out.println(
            intKey + " found at index = "
            + Arrays.binarySearch(intArr, intKey));

        System.out.println(
            intKey
            + " found at index = "
            + Arrays
                  .binarySearch(intArr, 1, 3, intKey));
        
    }
}
