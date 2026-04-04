//Decision Making - Product Demand Forecasting in a Warehouse
import java.util.*;
public class h22 {
    public static void main(String[] args) {
        //Take input
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double result;
        // Series: 1, 1, 2, 3, 4, 9, 8, 27, 16, 81, 32, 243, 64, 729, 128, 2187...
        //Check nth term is odd or even
        if (n%2 !=0){
            //1,2,4,8,16,32,64,128...
            result = Math.pow(2, n/2);
        }
        else{
            //1,3,9,27,81,243,729,2187
            result = Math.pow(3,(n/2)-1);
        }
        int r= (int)(result);
        System.out.println(r);
    }
}
