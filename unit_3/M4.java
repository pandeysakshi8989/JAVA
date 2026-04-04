class MyTask implements Runnable { 
    public void run() { 
        System.out.println("Thread running using Runnable interface"); 
    } 
} 
 
public class M4 { 
    public static void main(String[] args) { 
        Thread t1 = new Thread(new MyTask()); 
        t1.start(); 
    } 
} 