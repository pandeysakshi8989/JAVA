//Decision Making - Identifying Mango Trees in a Garden
import java.util.*;
public class h21 {
    public static void main(String[] args) {
        //Taking input
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int trees = sc.nextInt();

        int row_no = (trees -1)/cols+1;
        int col_no = (trees -1)%cols+1;

        if(row_no ==1 || col_no == 1|| col_no ==cols){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }    
}
