package Polymorphism;

public class PolyLearn {

	public static void main(String[] args) 
	{
	
	     PolyLearn obj= new PolyLearn();
	     obj.add(20,20);
	     obj.add(20,20,20);
		
	}
	
	
	public void add(int a, int b, int c)
	{
		int add = a + b + c;
		System.out.println("Added 3 values:" + add);
	}
	
	public void add(int a, int b)
	{
		int add = a + b;
		System.out.println("Added 2 values:" + add);
	}


}
