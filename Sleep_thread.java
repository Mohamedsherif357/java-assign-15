package Assign_15;

public class Sleep_thread {

	public static void main(String[] args) {
		try {
			System.out.println("program start");
		
		Thread.sleep(4000);
		System.out.println("program after 4 seconds");
		}
		catch(InterruptedException e) {
			System.out.println("Thread Interrupted");
			
		}
	}
	

}
