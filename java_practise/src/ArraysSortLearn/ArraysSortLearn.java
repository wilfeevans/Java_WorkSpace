package ArraysSortLearn;

import java.util.Arrays;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSourceType;

public class ArraysSortLearn {

	public static void main(String[] args) 
	{
	
		int[]  array= {34,56,12,97,35};
		Arrays.sort(array);
		for(int value: array)
		{
			   System.out.print(value +",");
			   
		}
		
		System.out.println();
		
		String[] str= {"A","G","K","B","P","S","V"};
		Arrays.sort(str);
		for(String st:str)
		{
			System.out.print(st +",");
		}
		
		
		

	}

}
