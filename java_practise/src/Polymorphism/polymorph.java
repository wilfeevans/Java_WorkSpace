package Polymorphism;

import java.util.Scanner;

public class polymorph {

	public static void main(String[] args)
	{
	
		polymorph  obj= new polymorph();
		
		System.out.println(" Enter the value you want to sum up either 2 or 3?");
		Scanner sc= new Scanner(System.in);
		int a=sc.nextInt();
		
				
		if(a==2)
		{
			System.out.println("Enter the two integer values you want to add?");
			int a1= sc.nextInt();
			int a2= sc.nextInt();
			obj.add(a1, a2);
		}
		else
		{
			System.out.println("Enter the three integer values you want to add?");
			int a1= sc.nextInt();
			int a2= sc.nextInt();
			int a3=sc.nextInt();
			obj.add(a1, a2,a3);
			
		}
		
		

	}
	
	
	public void add(int a, int b, int c)
	{
		int sum= a+b+c;
		System.out.println("Sum of three integers:" + sum);
		
	}
	
	public void add(int a, int b)
	{
		int sum= a+b;
		System.out.println("Sum of two integers:" + sum);
		
	}

}
