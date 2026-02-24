package JavaProgram;

import java.util.Scanner;

public class Fibnoccai {

	int a = 0;
	int b = 1;
	int c;
	
	public static void main(String[] args)
	{
	   // 0 1 1 2 3 5 8 13 21
		int a = 0;
		int b = 1;
		int c =0;
		
		System.out.println("Enter the Fibnoccai Value");
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		System.out.print(0 +" ");
		System.out.print(1 +" ");
			   
		 for(int i=2 ; i<size; i++)
		 {
			 c = a + b;
			 System.out.print(c +" ");
			 a = b;
			 b = c;
			 
			 
		 }
	 	
		
		
		
		
		

	}

}
