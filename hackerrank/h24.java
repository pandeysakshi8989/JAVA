//Decision Making - Finding Numerological Reduction of a Transaction ID

import java.util.Scanner;

class Num{

    int Findsum(int n){
        if(n<10){
            return n;
        }
       int sum=0;
       while(n>0){
        sum+=n%10;
        n/=10;
       }
       return Findsum(sum);
    }
}
public class h24 {
  public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Num num = new Num();
        System.out.println(num.Findsum(n));
  }}  
