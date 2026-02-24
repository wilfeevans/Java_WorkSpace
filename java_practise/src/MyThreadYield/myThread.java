package MyThreadYield;

public class myThread extends Thread
{

	public void run()
	{
		
		for(int i=0; i<10; i++)
		{
			
			System.out.println("Child Thread");
			Thread.yield();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		
	}
	
	
	
	
}
