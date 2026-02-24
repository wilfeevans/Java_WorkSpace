package ArraysBinarySearch;

import java.util.Arrays;
import java.util.Comparator;

public class ArraysBinarySearching {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
		System.out.println("=======Ascending Order Primitive Data Type============");
		int[] a= {23,45,89,41,5,97,74};
		Arrays.sort(a);
		for(int values: a)
		{
			System.out.print(values + ",");
		}
		System.out.println();
		System.out.println("Index value of 45");
		System.out.println(Arrays.binarySearch(a, 45));
		
		System.out.println("=======Ascending Order Object Type============");
		String[] str= {"Cat","Panther","Ant","Lion","Kiwi","Zebra","Elephant"};
		Arrays.sort(str);
		for(String s: str)
		{
			System.out.print(s + ", ");
		}
		System.out.println();
		System.out.println(Arrays.binarySearch(str, "Lion"));
		System.out.println(Arrays.binarySearch(str, "Tiger"));
	
		System.out.println("=======Descending Order Object Type============");
		Arrays.sort(str, new myComparator());
		for(String s1: str)
		{
			System.out.print(s1 + ",");
		}
		System.out.println();
		System.out.println(Arrays.binarySearch(str,"Lion",new myComparator()));
		System.out.println(Arrays.binarySearch(str,"Gorilla",new myComparator()));
		
		
		
		

	}

}
