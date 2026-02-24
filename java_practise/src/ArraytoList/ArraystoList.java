package ArraytoList;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArraystoList {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
		String[] str= {"D","A","W","Q","B"};
		List l=Arrays.asList(str);
		
		for(String s: str)
		{
			System.out.print(s);
			
		}
		System.out.println();
		Collections.sort(l);
		System.out.println(l);
		
		// Since List act as only reference and it is not the real list still it is Array only
		// Since array is fixed in size you cannot increase the length of the array
		// Since array is homogenous you cannot add an element with other data type you get run time exception
		
		//l.add("T"); 
		//l.remove(0);
		
		
		

	}

}
