package ArraysBinarySearch;

import java.util.Comparator;

public class myComparator implements Comparator
{

	public int compare(Object obj1, Object obj2)
	{
		
		String str1= (String) obj1;
		String str2= (String) obj2;
		return str2.compareTo(str1);
		
		
	}
	
	
	
	
	
}
