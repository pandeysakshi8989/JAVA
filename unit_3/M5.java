class Task extends Thread{ 
    public void run() { 
        System.out.println("Running: " + Thread.currentThread().getName()); 
    } 
} 
 
public class M5 { 
    public static void main(String[] args) { 
        Task t1 = new Task(); 
        Task t2 = new Task(); 
        Task t3 = new Task(); 
 
        t1.start(); 
        t2.start(); 
        t3.start(); 
    } 
} 