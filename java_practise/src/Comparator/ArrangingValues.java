package Comparator;

import java.util.TreeSet;

public class ArrangingValues {

	public static void main(String[] args) 
	{
		int[] value= {72,23,97,12,77,91,12,45,25,79};
		TreeSet ts= new TreeSet(new myComparator());
		
		for(int i=0; i<value.length; i++)
		{
			ts.add(value[i]);
		}

		System.out.println(ts);
	}

}
