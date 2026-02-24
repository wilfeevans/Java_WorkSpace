package StringConcat;

import java.util.Scanner;

public class Stringcreation {

	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the first name");
		String string1= sc.next();
		System.out.println("Enter the second name");
		String string2= sc.next();
		
		Stringcreation obj= new Stringcreation();
		String s3= obj.stringconcat(string1,string2);
		System.out.println("First Name and Last Name:" + s3);
		}
	
	public String stringconcat( String s1, String s2)
	{
	   String concat= s1 +"  " + s2;
	   return concat;
	   
				
	}

}
