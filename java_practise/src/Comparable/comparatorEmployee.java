package Comparable;

import java.util.Comparator;

public class comparatorEmployee implements Comparator
{

	@Override
	public int compare(Object obj1, Object obj2) {
		
		employee e1= (employee)obj1;
		employee e2= (employee)obj2;
		String s1= e1.name;
		String s2= e2.name;
		return s1.compareTo(s2);
		
		
	}

	
	
	
	
}
