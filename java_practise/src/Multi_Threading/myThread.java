package Multi_Threading;

public class myThread extends Thread
{
	
	public void run()
	{
		//for(int i=0;i<10;i++)
		//{
			System.out.println("Child Method");
			System.out.println(Thread.currentThread().getName());
			System.out.println(Thread.currentThread().getPriority());
		//}
		
	}
	
	

}
