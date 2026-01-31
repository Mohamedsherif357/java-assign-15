package Assign_15;

public class Synchronized_Example extends Thread {

    public void run() {
        synchronized (this) { 
        	
            try {
            	
                for (int i = 1; i <= 3; i++)
                {
                    System.out.println(Thread.currentThread().getName() + " : " + i);
                    
                    Thread.sleep(1000);   
                }
                
            } 
            catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
            
        }
        
    }

    public static void main(String[] args) {

        Synchronized_Example t1 = new Synchronized_Example();
        
        Synchronized_Example t2 = new Synchronized_Example();

        t1.setName("Thread-1");
        
        t2.setName("Thread-2");

        t1.start();
        t2.start();
    }
}
