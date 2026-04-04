
import java.util.*;
public class M4 {
    public static void main(String[] args){
    System.out.println("3 D array");
    int[][][] arr = {{{1,2},{3,4}},{{5,6},{7,8}},{{9,10},{11,12}}};
    int x = arr.length; // no. of matrix
    int y= arr[0].length; //no. of rows
    int z= arr[0][0].length; //no. of cols
    int num=5;
    for(int i=0;i<x;i++){
         System.out.println("Matrix: "+(i+1));
        for(int j=0;j<y;j++){
            for(int k=0;k<z;k++){
                arr[i][j][k] = num;
                num = num+5;
                System.out.print(arr[i][j][k]+" ");
            }
            System.out.println();
        }
    }
    System.out.println("User input array and count even and odd: ");
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of matrix: ");
    int matrix =sc.nextInt();
    System.out.println("Enter number of rows for each matrix: ");
    int row = sc.nextInt();
    System.out.println("Enter number of cols for each matrix: ");
    int col = sc.nextInt();
    int[][][] arr3D = new int[matrix][row][col];
    int value=0;
    int even=0;
    int odd=0;
    for(int i=0;i<matrix;i++){
        System.out.println("Matrix: "+(i+1));
        for(int j=0;j<row;j++){
            for(int k=0;k<col;k++){
                value = sc.nextInt();
                arr3D[i][j][k] = value;
                if(arr3D[i][j][k] % 2==0){
                    even++;
                }
                else{
                    odd++;
                }
            }
        }
    }
    for(int i=0;i<matrix;i++){
         System.out.println("Matrix: "+(i+1));
        for(int j=0;j<row;j++){
            for(int k=0;k<col;k++){
                System.out.print(arr3D[i][j][k]+" ");
            }
            System.out.println();
        }
    }
    System.out.println("Even: "+(even));
    System.out.println("Odd: "+(odd));

}
}