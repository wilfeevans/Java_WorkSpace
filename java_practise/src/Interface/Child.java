package Interface;

public class Child implements Parent1,Parent2
{

	@Override
	public void parent1()
	{
	    System.out.println("I am Parent1");
		
	}

	@Override
	public void parent2() 
	{
		 System.out.println("I am Parent2");
		
	}
	
	
	public static void main(String[] args) 
	{
		
		Child c= new Child();
		c.parent1();
		c.parent2();
		
		
	}

}
