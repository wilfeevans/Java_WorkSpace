package JavaProgram;

import java.util.Scanner;

public class FibnoccaiSer 
{
	
	//1 1 2 3 5 8 13 21......
	
	static int a = 1;
	static int b = 1; 
		
	public static void main(String[] args)
	{
		  System.out.println("Enter the FibnoccaiSeries");
		  Scanner sc= new Scanner(System.in);
		  int input = sc.nextInt();
		  System.out.print(a +"  ");
		  System.out.print(b +"   ");
		  for(int i=0; i<input; i++)
		  {
			  
			  int c = a + b;
			  a = b;
			  b = c;
			  System.out.print(c + "  ");
			
		  }
		
		
		
		
	}
	
	
	
	
	
	
	

}
