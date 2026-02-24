package MyComparator;

import java.util.Comparator;

public class MyComparators implements Comparator{
	
	public int compare(Object obj1, Object obj2)
	{
		String S1= (String) obj1;
		String S2= obj2.toString();
		return S2.compareTo(S1);
		
		
		
	}

	


}
