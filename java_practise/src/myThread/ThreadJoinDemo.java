package myThread;

public class ThreadJoinDemo {

	public static void main(String[] args) throws InterruptedException
	{
	
		myThread.mt=Thread.currentThread();
		myThread t= new myThread();
		t.start();
		
		
		for(int i=0; i<10 ; i++)
		{
			System.out.println("Main Thread");
			Thread.sleep(1000);
		}
		
		
		
		

	}

}
