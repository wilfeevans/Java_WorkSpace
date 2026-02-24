package InterviewLearn;

import java.util.Scanner;

public class FibnoccaiSeries {

	public static void main(String[] args) 
	{
		//0,1,1,2,3,5,8,13....
		
		System.out.println("Enter the Fibnoccai Series Number:");
		Scanner sc= new Scanner(System.in);
		int mylength = sc.nextInt();
		
		System.out.print("Fibnoccai Series of" +mylength +":"+"  ");
		int a=0;
		int b=1;
		
		for(int i=0; i<mylength; i++)
		{
		int c = a+b;
		System.out.print(a +" ");
		a = b;
		b = c;
		}
	}

}
