package ArrayList;

import java.util.Arrays;
import java.util.Comparator;

public class ArraysLearn {

	public static void main(String[] args) 
	{
		  String[] fruits= {"Orange","Apple","Lemon","Bananna","Grapse"};
          Arrays.sort(fruits);
          System.out.println(Arrays.toString(fruits));
          
          Arrays.sort(fruits,new myComparator());
          System.out.println(Arrays.toString(fruits));
     }
	
	static class myComparator implements Comparator<Object>
	{
		   public int compare(Object obj1, Object obj2)
		   {
			       String S1= obj1.toString();
			       String S2= obj2.toString();
			       return S2.compareTo(S1);
		   }
	}

}
