package Learnings;

import java.util.Scanner;

public class FibnoccaiSeries {

	public static void main(String[] args)
	{
	
		System.out.println("Enter the Number For Fibnoccai Series");
		Scanner sc= new Scanner(System.in);
		int size = sc.nextInt();
		
		int a=0,b=1;
		for(int i=0; i<size; i++)
		{
			System.out.println(a +" ");
			int next =a+b;
			a=b;
			b=next;
		}
		
		
	}

}
