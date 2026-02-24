package ThreadLock;

import java.util.concurrent.locks.ReentrantLock;

public class myThread extends Thread
{
	Display d;
	String name;
	
	myThread(Display d, String name)
	{
		this.d=d;
		this.name=name;		
	}
	
	public void run()
	{
	
		d.wish(name);	
		
	}
	
	
	
	
}
