package Interview;

import java.util.Scanner;

public class FibnoacciSeries {

	public static void main(String[] args) 
	{
	
		 // 0 1 1 2 3 5 8 12
		
		System.out.println("Enter the number you want for fibnoccai");
		Scanner sc= new Scanner(System.in);
		int value  = sc.nextInt();
		
		int a = 0;
		int b = 1; 
		
		for(int i=0; i<value; i++)
		{
			int c = a + b;
			System.out.print(a +" ");
			a = b;
			b = c; 
			
			
		}
		 
		 
		

	}

}
