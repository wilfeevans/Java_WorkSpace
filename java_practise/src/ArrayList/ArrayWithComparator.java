package ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ArrayWithComparator {

	public static void main(String[] args)
	{
	
		ArrayList al= new ArrayList();
		al.add(23);
		al.add(15);
		al.add(79);
		al.add(5);
		al.add(90);
		al.add(79);
		
		System.out.println(al);
		
		//Collections concept
		
		Collections.sort(al);
		System.out.println(al);
		Collections.reverse(al);
		System.out.println(al);
		Collections.sort(al,new LetComparator());
		System.out.println(al);
		Collections.sort(al,Collections.reverseOrder(new LetComparator()));
		System.out.println(al);
	}
	

	static class LetComparator implements Comparator<Object>
	{
	@Override
	public int compare(Object o1, Object o2)
    {
	    Integer I1=(Integer) o1;
	    Integer I2=(Integer) o2;
	    return -I2.compareTo(I1);
	}

	}
	
	
	
}


