//Decision Making - Emma's Travel Scheduler
import java.util.*;
public class h20 {
    public static void main(String[] args){
        // Take input
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        int month = sc.nextInt();

        //Check if year is between 1900 and 9999
        if(year < 1900 || year >9999){
            System.out.println(0);
        }
        else if (month <1 || month >12){
            System.out.println(0);
        }
        else{
            //Check if year is leap year
            boolean leap = false;
            if((year% 400 ==0 )|| ((year % 4==0)&&(year %100 !=0))){
                leap = true;
            }

            // Check for each month 
            if(month ==2)
            {
                if(leap == true){
                    System.out.println("29 Days");
                }
                else{
                    System.out.println("28 Days");
                }
            }

            else if(month == 4 || month == 6 || month==9 || month == 11){
                System.out.println("30 Days");
            }

            else{
                System.out.println("31 Days");
            }
        }
    }
}
