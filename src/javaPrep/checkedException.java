package javaPrep;

public class checkedException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Program started");
		System.out.println("Program is in progress");
		
		//wait for 5sec
		try {
		Thread.sleep(5000);
		}
		catch(InterruptedException e) {
			
		}	
		
		System.out.println("Program finished");
		System.out.println("Program exited");
	}

}
