package Polymorphism;

import java.util.Scanner;

public class valuepassing {

	public static void main(String[] args) 
	{
		
	    valuepassing  obj= new valuepassing();
		System.out.println("Enter the options 1 or 2");
		System.out.println("Option 1: user should enter email and password");
		System.out.println("Option 2: user should enter mobile and password");
          	
		Scanner sc= new Scanner(System.in);
		int option=sc.nextInt();
		if(option==1)
		{
			System.out.println("Enter the Email");
			String email=sc.next();
			
			System.out.println("Enter the Password");
			String password=sc.next();
			obj.login(email, password);
			
		}
		
		else
		{
			System.out.println("Enter the Mobile");
			int mobile=sc.nextInt();
			
			System.out.println("Enter the Password");
			String password=sc.next();
			obj.login(mobile, password);
			
			
		}
		

	}
	
	public void login(String email, String password)
	{
		System.out.println("Email:" + email);
		System.out.println("Password:" + password );
	}
	
	public void login(int mobile, String password)
	{
		System.out.println("Mobile:" + mobile );
		System.out.println("Password:" + password );
	}

}
