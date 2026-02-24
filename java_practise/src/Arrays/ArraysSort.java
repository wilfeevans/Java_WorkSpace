package Arrays;

import java.util.Arrays;

public class ArraysSort {

	public static void main(String[] args)
{
		int[] array= {23,45,76,67,93,27,91,16,7};
		System.out.println("==========Ascending Order=========");
		Arrays.sort(array);
		for(int a1: array)
		{
			
			System.out.print( a1 + ",");
		}
		
		
		System.out.println();
		
		System.out.println("==========Ascending Order=========");
		String[] str= {"Cat","Panther","Ant","Lion","Kiwi","Zebra","Elephant"};
		Arrays.sort(str);
		for(String s1: str)
		{
			System.out.print( s1 + ",");
		}
 		
		System.out.println();		
		System.out.println("==========Descending Order=========");
		Arrays.sort(str, new myComparator());
		for(String s2: str)
		{
			System.out.print(s2 + ",");
		}
		
		
		
		

	}

}
