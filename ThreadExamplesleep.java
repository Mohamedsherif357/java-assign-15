package Assign_15;

public class ThreadExamplesleep extends Thread {

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(i);
                Thread.sleep(1000); 
            }
            
        } 
        catch (InterruptedException e) {
         
        	System.out.println("Thread interrupted");
        }
    }
    

    public static void main(String[] args) {

        ThreadExamplesleep t = new ThreadExamplesleep();
        t.start();                                      
    }
}
