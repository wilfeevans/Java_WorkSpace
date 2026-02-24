package InterviewPractise;

public class ConstructorChaining 
{
	
	public ConstructorChaining()
	{
		this(10);  
		System.out.println("No Argument Constructor");
		
	}
	
	public ConstructorChaining(int X)
	{
		this("wilfred",101);
		System.out.println("Number: " +X);
		
	}
	
	public ConstructorChaining(String name,int id)
	{
		System.out.println("Name: " +name  +"ID :" +id);
	}
	 
	public static void main(String[] args)
	{
		ConstructorChaining con= new ConstructorChaining();
		
		
	}

}
