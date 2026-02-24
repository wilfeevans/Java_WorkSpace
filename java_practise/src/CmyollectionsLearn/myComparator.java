package CmyollectionsLearn;

import java.util.Comparator;

public class myComparator implements Comparator
{
	
		public int compare(Object obj1, Object obj2)
		{
			Integer  value1=(Integer) obj1;
			Integer  value2=(Integer) obj2;
			return    value1.compareTo(value2);
			
		}
		
	

	
	
	
	
	
}
