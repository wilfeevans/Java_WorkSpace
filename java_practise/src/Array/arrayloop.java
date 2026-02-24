package Array;

import java.util.Scanner;

public class arrayloop {

	public static void main(String[] args)
	{
		System.out.println("Enter the number of values for array");
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		int[] array= new int[n];
		//int  array[]=new int[n];
		//int  []array= new int[n];
		
		System.out.println("Enter the values");
		
		int i;
		for(i=0; i<n; i++)
		{
			int x=sc.nextInt();
			array[i]=x;
			
		}
		for(int j=0; j<n;j++)
		{
		System.out.println("array"+"["+ j +"]" + array[j]);
		}
		
		
		

	}

}
