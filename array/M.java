import java.util.*;
public class M {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
    int num=1;
    int row = sc.nextInt();
   
    int[][] arr2D = new int[row][];
    for(int i=0;i<row;i++){
         int col = sc.nextInt();
          arr2D[i] = new int[col];
        for(int j=0;j<col;j++){
            arr2D[i][j]=num++;
        }
    }
    for(int i=0;i<row;i++){
        for(int j=0;j<arr2D[i].length;j++){
            System.out.print(arr2D[i][j]+" ");
        }
        System.out.println();
    }
   
    }
}