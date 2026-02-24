package CollectionsBinarySearch;

import java.util.Comparator;

public class latestComparator implements Comparator 
{

	public int compare(Object obj1, Object obj2)
	{
		Integer I1= (Integer) obj1;
		Integer I2= new Integer((int)obj2);
		return I1.compareTo(I2);
				
	}
	
	
	
	
}
