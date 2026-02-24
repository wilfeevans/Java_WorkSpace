package ThreadLock;

public class ReentrantLock {

	public static void main(String[] args) 
	{
				
		Display d= new Display();
		myThread t1= new myThread(d,"Durga");
		myThread t2= new myThread(d,"software");
		t1.start();
		t2.start();

	}

}
