package Method_Creation;

import java.util.Scanner;

public class MethodLearning 
{
	
    	
	public static void main(String[] args) 
	{
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the value of a");
		int a=sc.nextInt();
		
		System.out.println("Enter the value of b");
		int b=sc.nextInt();
		
		MethodLearning obj= new MethodLearning();
		int s= obj.addition(a, b);
		obj.print(s);
		
	}
	
	public int addition(int a, int b)
	{
		int sum= a + b;
		return sum;		
			
		
		
	}
	
	public void print(int s)
	{
		System.out.println("Sum of two numbers:" + s);
		
	}
}
