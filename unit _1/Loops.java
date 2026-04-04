public class Loops {
    public static void main(String[] args)
    {
        // for loop
        for (int i = 0; i <= 10; i++) {
            System.out.print(i + " ");
        }
        // enhanced for loop
        String[] names = { "Sweta", "Gudly", "Amiya" };

        for (String name : names) {
            System.out.println("Name: " + name);
        }

        //while loop
        int i = 0;
        while (i <= 10) {
            System.out.print(i + " ");
            i++;
        }

        // do while loop
        int j = 0;
        do {
            System.out.print(j + " ");
            j++;
        } while (j <= 10);

        // for (int i = 0; i < 5; i--) {

        //     System.out.println(
        //         "This loop will run forever");
        // }
        // while(true)
        // {
        //     System.out.println(
        //         "Basic example of infinte loop");
        // }

        for (int k = 0; k <= 5; k++) {
            System.out.print(k + " ");
        }

        for (int l = 0; l < 5; l++) {
            if (l == 2) {
              
                // Modifies the loop variable and skips
                // the next iteration
                l++;
            }
        }
            System.out.println(i);

            for (int m = 0; m < 10; m++) {
          
            // Empty body no operations
        }

}
}
