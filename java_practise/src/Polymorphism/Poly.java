package Polymorphism;

import java.util.Scanner;

public class Poly {

	public static void main(String[] args) 
	{
	
	      Poly p= new Poly();
	      
	      System.out.println("Enter either 2 or 3 values. What value you like to enter");
	      Scanner sc= new Scanner(System.in);
	      int value=sc.nextInt();
	      
	      System.out.println("Enter the values seprated by ,");
	      int two = sc.nextInt();
	      
	      System.out.println(value);
	      if(value==2)
	      {
	    	  p.add(two,two);
	      }
	      
	      		
      
	}
	
		
	public void add(int a, int b, int c)
	{
		System.out.println("Two values");
		
	}
	
	public void add(int a, int b)
	{
		
		
		
	}

}
