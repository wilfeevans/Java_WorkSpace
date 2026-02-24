package Polymorphism;

public class vararchmethod {

	public static void main(String[] args) 
	{
	
		vararchmethod obj= new vararchmethod();
		obj.add(20,30,40,50,70);
		obj.add(10,20,23,40,50,60,34);
		obj.add(23,12,40,50);
		obj.add(10,20);
		
		
	}
	
	public void add(int...var)
	{
		int sum=0;
		for(int i=0; i<var.length; i++)
		{
			sum=sum+var[i];
			
		}
		System.out.println("Sum:" +sum);
		
	}

}
