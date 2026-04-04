/*
A multi-dimensional array in Java is an array of arrays that allows data to be stored in tabular form such as rows and columns.
It is commonly used to represent matrices, tables, and grids in programs. 
Two-Dimensional Array (2D-Array)
A 2D array represents data in rows and columns. 
It can be understood as an array of 1D arrays.
Syntax
data_type[][] array_name = new data_type[x][y];
array_name[row_index][col_index] = value;
*/

import java.util.Scanner;

public class A4_2DArray{
    public static void main(String[] args){
        // Declaring a 2D array
        int[][] arr;

        // Initializing row and column sizes
        arr = new int[1][3];

        // Assigning values
        arr[0][0] = 3;
        arr[0][1] = 5;
        arr[0][2] = 7;

        // Displaying values
        System.out.println("arr[0][0] = " + arr[0][0]);
        System.out.println("arr[0][1] = " + arr[0][1]);
        System.out.println("arr[0][2] = " + arr[0][2]);

        System.out.println("add the values directly to the array while declaring the array.");
        // Array Intialised and Assigned
        int[][] arr1 = { { 1, 2 }, { 3, 4 } };

      	// Printing the Array
        for (int i = 0; i < 2; i++){
            for (int j = 0; j < 2; j++)
                System.out.print(arr1[i][j]+" ");
          	System.out.println();
    	}

        System.out.println("Values can also be updated during execution, either through user input or by using variables.");
        // Row and Columns in Array
        int n = 2;
        int m = 2;

      	// Array declared and initialized
        int[][] arr2 = new int[n][m];

        int it = 1;
      
      	// Assigning the values to array
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr2[i][j] = it;
                it++;
            }
        }

      	// Printing the Array
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++)
                System.out.print(arr2[i][j] + " ");
            System.out.println();
        }

       //Accessing array elements
       System.out.println("a[1][1] : " + arr2[1][1]); 

        System.out.println("Java program to demonstrate how to create Two Dimensional Array with User input.");

        Scanner sc = new Scanner(System.in);

      	// Taking Number of Rows and Columns from User
        System.out.print("Enter number of rows: ");
      	int row = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int col = sc.nextInt();

        int[][] arr3= new int[row][col];

        System.out.println("Enter elements of array: ");

        // Taking input from user for each element of array using nested for loop
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr3[i][j]= sc.nextInt();
            }
        }

      
         System.out.println("Elements of array are: ");
      	// Printing Elements of Arrays
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(arr3[i][j]+ " ");
            }

            System.out.println();
        }
        sc.close();

    }
}
