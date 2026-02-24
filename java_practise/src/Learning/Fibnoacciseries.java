package Learning;

import java.util.Scanner;

public class Fibnoacciseries {

	public static void main(String[] args)
	{
	
		System.out.println("Enter the fibnocacci Series Value");
		Scanner sc= new Scanner(System.in);
		int length = sc.nextInt();
		
		int a=0, b=1;
		
		for(int i=0; i<length; i++)
		{
			System.out.print(a +" ");
			int next = a + b;
			a=b;
			b=next;
		}
		
		
		

	}

}
