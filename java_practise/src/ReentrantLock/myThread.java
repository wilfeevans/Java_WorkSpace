package ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class myThread extends Thread
{
	ReentrantLock l=new ReentrantLock();
	
	myThread(String name)
	{
		super(name);
	}
	
	  public void run()
	  {
		  if(l.tryLock())
		  {
			  System.out.println(Thread.currentThread().getName() +  "Processing with lock ");
		  
		        try 
		        {
					Thread.sleep(2000);
				} 
		        catch (InterruptedException e) 
		        {
					
					e.printStackTrace();
				}
		  }
		  
		  else
		  {
			  System.out.println(Thread.currentThread().getName() + "waiting for lock");
		  }
		  
	  }
	
	
	
	

}
