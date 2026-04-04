class LifeCycle extends Thread { 
    public void run() { 
        System.out.println("Thread is running"); 
        try { 
            Thread.sleep(1000);  // Timed Waiting 
        } catch (InterruptedException e) { 
            System.out.println(e); 
        } 
        System.out.println("Thread completed"); 
    } 
 
    public static void main(String[] args) { 
        LifeCycle t = new LifeCycle(); 
        System.out.println("State: " + t.getState()); // NEW
         t.start(); 
        System.out.println("State after start: " + t.getState()); 
 
        try { 
            Thread.sleep(500); 
            System.out.println("State during sleep: " + t.getState()); 
        } catch (Exception e) {} 
 
        try { 
            t.join(); 
        } catch (Exception e) {} 
 
        System.out.println("State after completion: " + t.getState()); 
    } 
} 