package InterviewLearn;

import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetLearn {
	
	
	
	public static void main(String[] args)
	{
	
		int[] array1 = {-736363,36,36363,-99191,-34,63363,763737};
		int[] array2 = {-9929,636373,63636,89,12,-19919,34};
		
		TreeSet ts= new TreeSet();	
		
		for(int i=0; i<array1.length; i++)
		{
			ts.add(array1[i]);
		}
		
		for(int j=0; j<array2.length; j++)
		{
			ts.add(array2[j]);
		}
		
		System.out.println("Ascending Order :" + ts);
		
		
       TreeSet dts= new TreeSet(new myComparator());	
		
		for(int i=0; i<array1.length; i++)
		{
			dts.add(array1[i]);
		}
		
		for(int j=0; j<array2.length; j++)
		{
			dts.add(array2[j]);
		}
		
		System.out.println("Descending Order :" + dts);
	
		
	}
		
	}


class myComparator implements Comparator
{
	 
	 public int compare(Object obj1,Object obj2)
	 {
		 
		 Integer I1= new Integer((int) obj1);
		 Integer I2= new Integer((int) obj2);
		 return I2.compareTo(I1);
	 }

	 
}

