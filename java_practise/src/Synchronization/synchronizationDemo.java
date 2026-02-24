package Synchronization;

public class synchronizationDemo {

	public static void main(String[] args) 
	{
	
		Display d= new Display();
		myThread t1= new myThread(d,"Dhoni");
		myThread t2= new myThread(d,"Sachin");
		t1.start();
		t2.start();
	
		
		

	}

}
