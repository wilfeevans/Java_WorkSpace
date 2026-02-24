package Multi_Threading;

public class ThreadDemoing {

	public static void main(String[] args) 
	{
	
		myThread t= new myThread();
		t.start();
		System.out.println(Thread.currentThread().getName());
		Thread.currentThread().setName("King Thread");
		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
		Thread.currentThread().setPriority(7);
		System.out.println(Thread.currentThread().getPriority());
		
		
		
		
		
		
		
		

	}

}
