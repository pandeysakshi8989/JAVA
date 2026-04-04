//Example (Compile-time Error) 
/* 
public class Test { 
    public static void main(String[] args) { 
        int a = 10; 
        System.out.println(a); 
    }
}
    */

/*
        int a = 10
                  ^
Test.java:6: error: reached end of file while parsing
    }
     ^
2 errors
*/


// Example: Type Mismatch 
/*
public class Test { 
    public static void main(String[] args) { 
        int num = "Java"; 
    } 
} 
    */

//Example (Runtime Error) 
/* 
public class Test { 
    public static void main(String[] args) { 
        int a = 10, b = 0; 
        int result = a / b; 
        System.out.println(result); 
    } 
}
    */

// Example: Array Index Error 
/*
public class Test { 
    public static void main(String[] args) { 
        int[] arr = {1, 2, 3}; 
        System.out.println(arr[5]); 
    } 
} 
    */

// Example (Logical Error) 

public class Test { 
    public static void main(String[] args) { 
        int length = 10, breadth = 5; 
        int area = length + breadth; // Logical mistake 
        System.out.println("Area: " + area); 
    } 
} 
   
int i=1;
while(i<=10){
print(i)
}