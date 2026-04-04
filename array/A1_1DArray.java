/*
An array is a collection of elements of the same data type
stored in contiguous memory locations.
It allows multiple values to be stored under a single name 
and accessed using an index.
*/
public class A1_1DArray {

    public static void main(String[] args){

    //Primitive types - size is fixed
    System.out.print("Primitive Array -> ");
    //Initalization an Array
    int n=5;
    int num=0;
    int arr[] = new int[n];
    for (int i = 0; i < arr.length; i++) {
        arr[i]=num++;
        System.out.print(arr[i]+" ");
    } 
    System.out.println();
    // Accessing fourth element
    System.out.println(arr[3] + " ");
    // Updating first element
    arr[0] = 90;
    System.out.println(arr[0]);
    // Traversing and printing array
    for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
    }
    System.out.println("");
    //Size of array
    System.out.println("Size of array: " + arr.length);
    System.out.println(
            "Trying to access element outside the size of array");
    //System.out.println(arr[5]);

}
}
