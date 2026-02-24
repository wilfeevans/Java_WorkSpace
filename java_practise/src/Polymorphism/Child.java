package Polymorphism;

public class Child extends Parent{

	public static void main(String[] args)
	{
		Child c= new Child();
		c.HomeLoan();
		
		Integer d= new Integer(34);
		System.out.println(d);
       
		
	}
	
	
	
	public int HomeLoan()
	{
		return 5;
		
	}

}
