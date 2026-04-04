import java.util.*;
public class M3 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of rows and columns:");
    int row = sc.nextInt();
    int col = sc.nextInt();
       System.out.println("2D array");
       int[][] arr= new int[row][col];
       int num=1;
       System.out.println("Getting values: ");
       for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            arr[i][j]= num++;
        }
       }
       System.out.println("Traversing and Printing: ");
       for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
       }
         System.out.println("initalizing values");
         int[][] arr2 = {{1,2},{3,4}};
         System.out.println("Traversing and Printing: ");
       for(int i=0;i<2;i++){
        for(int j=0;j<2;j++){
            System.out.print(arr2[i][j]+" ");
        }
        System.out.println();
       }

    }
}