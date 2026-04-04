//Decision Making - Machine Settings Adjustment for Precision Manufacturing
import java.util.*;
public class h23{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //Series....0,0,2,1,4,2,6,3,8,4...
        // check nth term is odd or even
        if (n%2!=0){
            // follow second odd series...0,2,4,6,8...
            System.out.println(n-1);
        }
        else{
            // follow first even series ...0,1,2,3..
            System.out.println((n-2)/2);
        }
    }

}