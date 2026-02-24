package Join_Multithreading;



public class ThreadJoinDemo {

	public static void main(String[] args) throws InterruptedException
	{
	
				
		myThread t= new myThread();
		t.start();
		t.join();
		for(int i=0; i<10; i++)
		{
			System.out.println("Main Thread");
			Thread.sleep(1000);
		}
		
		
		

	}

}
