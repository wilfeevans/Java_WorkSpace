package Interview;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args)
	{
	
		 System.out.println("Enter the value");
		 Scanner sc = new Scanner(System.in);
		 String str = sc.next();
		 
		 StringBuffer sb= new StringBuffer(str);
		 		 
		 if(str.equals(sb.reverse().toString()))
		 {
			 System.out.println("Palindrome");
		 }
		 else
		 {
			 
			 System.out.println("Not A Palindrome");
		 }
		 
		 

		
		
		

	}

}
