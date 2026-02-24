package Inheritance;

public class ParentA {

	public static void main(String[] args) 
	{
	
		ParentA obj= new ParentA();
		obj.add(100,200);
			
		
		

	}
	
	
	public void add(int a, int b)
	{
		
		int sum= a + b;
		System.out.println("Sum:" + sum);
		
	}

}
