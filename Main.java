import java.util.*;
public class Main {
    public static void main(String[] args){
        //Array -> that stores more than one value at atime
        // int num -> 1 integer
        //int[] num -> 1 to n 
        // Syntax data type  dimension [][][] array_name = new datatype [size][size][]
        //1 D Array => num[] =
        //2 D => num[][]
        //3 D => num[][][]
        //int arr1D = {1,2,3,4}; -> one line/ dimension -> index starts from zero -> 1-> arr1D[0]
        //int arr2D= { {1,2},{3,4}}; -> combination of 1D arrays 
        /*
        1 2 -> row 1 -> 1=> arr2D[0][0]
        3 4
         */
       // int arr3D = {{{1,2},{3,4}},{{4,5},{6,7}}}; -> combination of 2D arrays which in turn again combination of 1D array

       Scanner sc = new Scanner(System.in);
      
    //    System.out.println("Size of 1D Array: ");
    //    int s= sc.nextInt();
    //    int[] arr1D= new int[s];
    //    System.out.println("Taking values for 1D Array");
    //    for(int i=0;i<s;i++){
    //     arr1D[i] = sc.nextInt();
    //    }
    //    System.out.println("Traversing in Array:");
    //    for(int i=0; i<s;i++){
    //     System.out.print(arr1D[i]+" ");
    //    }
    //    System.out.println("Get my array1D");
    //    //Update
    //    arr1D[2]=100;
    //    System.out.println(arr1D[2]);
    int num=1;
    int row = sc.nextInt();
    //int col = sc.nextInt();
   
    int[][] arr2D = new int[row][];
    for(int i=0;i<row;i++){
        int col = sc.nextInt();
        arr2D[i] = new int[col];
        for(int j=0;j<col;j++){
            //Task 
            arr2D[i][j]=num++;
            //System.out.print(arr2D[i][j]+" ");
        }
        //System.out.println();
    }

    //Task every row has different number of cols.

    for(int i=0;i<row;i++){
        for(int j=0;j<arr2D[i].length;j++){
            System.out.print(arr2D[i][j]+" ");
        }
        System.out.println();
    }
    //Array with different number of cols for each row -> Jagged array
   
    }
}