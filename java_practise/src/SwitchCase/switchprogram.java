package SwitchCase;

import java.util.Scanner;

public class switchprogram {

	public static void main(String[] args)
	{
		System.out.println("Enter the day");
		Scanner sc= new Scanner(System.in);
		int day=sc.nextInt();
		
	
		switch(day) 
		{
		case 1: 
			
			System.out.println("Monday");
			break;
						
		case 2: 
			
			System.out.println("Tuesday");	
			break;
			
		case 3:
			
			System.out.println("Wednesday");
			break;
			
		case 4: 
		
			System.out.println("Thursday");
			break;
			
		case 5:
			
			System.out.println("Friday");
			break;
			
			default: 
				System.out.println("The value is not there to print the day");
		        break; 
		}
		
		

	}

}
