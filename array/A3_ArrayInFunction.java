

public class A3_ArrayInFunction {
    public static void sum(int[] arr)
    {
        // getting sum of array values
        int sum = 0;

        for (int i = 0; i < arr.length; i++)
            sum += arr[i];

        System.out.println("sum of array values : " + sum);
    }
    public static int[] m1()
    {
        // returning  array
        return new int[] { 1, 2, 3 };
    }

   // Driver method
    public static void main(String args[])
    {
        int arr[] = { 3, 1, 2, 5, 4 };

        // passing array to method sum
        sum(arr);
        // returning array to method m1
        int arr1[] = m1();

        for (int i = 0; i < arr1.length; i++)
            System.out.print(arr1[i] + " ");
    } 
}
