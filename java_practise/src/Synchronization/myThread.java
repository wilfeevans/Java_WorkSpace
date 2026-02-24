package Synchronization;

public class myThread extends Thread
{
	Display d;
	String name;
	
	public myThread(Display d, String name)
	{
		this.d= d;
		this.name= name;
	}
	
	
	public void run()
	{
		try {
			d.wish(name);
		} 
		
		catch (InterruptedException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		
	}
	

}
