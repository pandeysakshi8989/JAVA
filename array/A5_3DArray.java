/*
3D-Array is a complex form of a multidimensional array.
A 3D-array can be seen as an array of 2D array
*/

import java.util.Scanner;

public class A5_3DArray {
        public static void main(String[] args) {
            
        System.out.println("Java program to show how to create and print 3D array.");

        // Array Created and Initialized
        int[][][] arr4 = { { { 1, 2 }, { 3, 4 } }, { { 5, 6 }, { 7, 8 } } };
      
      	// Defining the x,y,z in Multi-dimensional Array
      	int n4 = arr4.length;
      	int m4 = arr4[0].length;
      	int o4 = arr4[0][0].length;

        // Printing the Array
        for (int i = 0; i < n4; i++) {
            for (int j = 0; j < m4; j++) {
            for (int k = 0; k < o4; k++) {
                System.out.println("arr4[" + i + "][" + j + "][" + k + "] = " + arr4[i][j][k]);
            }
            }
        }

        System.out.println(": Java program to assigning the values in 3D array using indexes.");
         int[][][] arr5 = new int[2][2][2];
      
      	// Three Dimensional x,y,z dimension
      	int n=arr5.length;
        int m=arr5[0].length;
      	int o=arr5[0][0].length;
      
      	int it=1;
      
        // Assigning the values to array
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
              	for(int k=0; k < o; k++){
                	arr5[i][j][k] = it;
                	it++;
                }
            }
        }

      	// Printing the Array
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++){
              for(int k=0; k < o; k++)
                	System.out.print(arr5[i][j][k] + " ");
            	System.out.println();
            }
          	System.out.println();
        }

        //Accessing the elements of 3D array using indexes.
       // Printing array at index 0 , 0 , 0
        System.out.println("arr[0][0][0] = "+arr5[0][0][0]);
        
        //Taking a input from user of multidimensional array (Runtime) and print the count of even and odd number given by user.

        Scanner s = new Scanner(System.in);

        // Number of rows
        int n6 = s.nextInt();

        // Initialize a 2D array
        int[][] arr6 = new int[n6][];
        int t6 = 0;

        // Input for each row
        for (int i = 0; i < n6; i++) {
            int m6 = s.nextInt();
            // Assuming all rows have the same column count
            t6 = m6;
            arr6[i] = new int[m6];

            for (int j = 0; j < m6; j++) {
                arr6[i][j] = s.nextInt();
            }
        }

        int odd = 0, even = 0;

        System.out.println("Rows " + n6 + " with " + t6
                           + " Columns");
        System.out.println("Elements of Array:");

        // Print the entire array and count even/odd numbers
        for (int i = 0; i < n6; i++) {
            for (int j = 0; j < arr6[i].length; j++) {
                System.out.print(arr6[i][j] + " ");

                // Count even and odd numbers
                if (arr6[i][j] % 2 == 0) {
                    even++;
                }
                else {
                    odd++;
                }
            }
            System.out.println();
        }

        // Print the aggregated results
        System.out.println("Even: " + even
                           + ", Odd: " + odd);

        s.close();
}
}
