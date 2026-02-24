package ReentrantLock;

public class Display {

	public static void main(String[] args) 
	{
	
		myThread t1= new myThread("First name");
		myThread t2= new myThread("Second name");
		t1.start();
		t2.start();

	}

}
