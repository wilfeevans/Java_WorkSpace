package ThreadDaemon;

public class DaemonCheck {

	public static void main(String[] args) 
	{
		
		myThread t= new myThread();
		
		System.out.println(t.isDaemon());
			
		t.setDaemon(true);
		t.start();
		
		System.out.println("End of Thread");
		
				
		
		

	}

}
