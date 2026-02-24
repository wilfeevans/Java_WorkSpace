package ArraytoList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArraytoListsort {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		int[] a= {12,92,45,72,34,25};
		//List l=Arrays.asList(a);
		//System.out.println(l);
		
		List list= Arrays.asList(a);
		for(int i:a)
		{
			System.out.println(i);
		}
		
		System.out.println();
		//Collections.sort(list);
		System.out.println(list);
		
		
		
		

	}

}
