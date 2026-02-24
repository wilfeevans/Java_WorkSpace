package Thread_Communication;

public class myThread extends Thread
{
	int total=0 ;

	public void run()
	{
		System.out.println("Child Thread is processing to give notification");
		synchronized(this)
		{
		for(int i=0; i<=100; i++)
		{
			total= total+i;
			
				
		}
		System.out.println("Child Thread got the notification and handed over to main");
		 this.notify();
		}
			
			
		
		
		
	}
	
	
	
	
	
}
