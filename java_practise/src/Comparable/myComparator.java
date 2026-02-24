package Comparable;

import java.util.Comparator;

public class myComparator implements Comparator
{

	@Override
	public int compare(Object obj1, Object obj2) 
	{
		String str1= obj1.toString();
		String str2= obj2.toString();
		int s1= str1.length();
		int s2= str2.length();
		
		if(s1<s2)
		{
			return +1;
		}
		else if(s1>s2)
		{
			return -1;
		}
		
		else
		{
			return str1.compareTo(str2);
		}
		
		
		
	}

	
}
