package Thread_Communication;

public class ThreadCommunicationDemo {

	public static void main(String[] args) throws InterruptedException
	{
		
		myThread  t= new myThread();
		t.start();
		
		System.out.println("Main Thread waiting for notification");
		
		synchronized(t)
		{
		t.wait();
		System.out.println("Main Thread receieved the notification");
		System.out.println(t.total);
		
		}

	}

}
