package MyThreadYield;

public class yieldDemo {

	public static void main(String[] args) throws InterruptedException
	{
	
		myThread t= new myThread();
		t.start();
		for(int i=0;i<10;i++)
		{
			
			System.out.println("Main Thread");
			Thread.sleep(1000);
			
		}
		
		
		
		
		
		

	}

}
