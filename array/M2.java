public class M2 {
    public static void main(String[] args){
        System.out.println("1D Array");
        System.out.println("Primitive Array");
        int n=5;
        int num=0;
        //int arr[] = new int[n];
        int[] arr = new int[n];
        System.out.println("Element before "+arr[2]);
        for(int i=0; i<n;i++){
            arr[i]=num++;
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
         System.out.println("access elements");
        System.out.println(arr[2]);
         System.out.println("update element");
        arr[3]=100;
         System.out.println("Traversing and printing ");
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
         System.out.println("Size of array");
        System.out.println(arr.length);
         System.out.println("trying get element outside array");
         //System.out.println(arr[5]);


        
    }
}