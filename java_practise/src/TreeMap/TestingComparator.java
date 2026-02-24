package TreeMap;

import java.util.Comparator;

public class TestingComparator implements Comparator
{

	public int compare(Object obj1, Object obj2)
	{
		String str1= obj1.toString();
		String str2= obj2.toString();
		return str2.compareTo(str1);
		
		
	}
	
	
	
}
