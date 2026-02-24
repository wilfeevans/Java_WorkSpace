package Comparator;

import java.util.Comparator;

public class myComparator implements Comparator
{

	
	@Override
	public int compare(Object obj1, Object obj2) {
		
		Integer I1=(Integer) obj1;
		Integer I2=(Integer) obj2;
		return -I1.compareTo(I2);
	}

	
	
	
}
