package ExecutorService;

public class PrintJob implements Runnable
{

	String name;
	
	PrintJob(String name)
	{
		this.name=name;
	}
	
	public void run()
	{
		System.out.println(name+ ":" + Thread.currentThread().getName()  + "job started by thread ");
		
		try {
			Thread.sleep(2000);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
		
		System.out.println(name+ ":" + Thread.currentThread().getName() + "job completed by thread ");
		
	}
	
	
	
}
