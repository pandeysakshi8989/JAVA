import java.util.*;
import java.io.*;
public class h61{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num=1;
        for(int i=1 ;i<=n;i++){
            int[] row = new int[i];
            for(int j =0; j<i;j++){
                row[j] = num++;
            }//
                if(i%2==0){
                    for(int k=i-1;k>=0;k--){
                        System.out.print(row[k]);
                        if(k!=0){
                            System.out.print("*");
                        }//
                    }//
                }//
                else{
                    for(int k=0;k<i;k++){
                        System.out.print(row[k]);
                        if(k!=i-1){
                            System.out.print("*");
                        }//
                    }//   
                }//
        System.out.println();
        }// for outer
    }
}
