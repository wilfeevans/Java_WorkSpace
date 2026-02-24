package InterviewLearn;

import java.util.ArrayList;
import java.util.Collections;

public class AscDescLearn {

	public static void main(String[] args)
	{
	
		 int[] array1 = {-736363,36,36363,-99191,-34,63363,763737};
		 int[] array2 = {-9929,636373,63636,89,12,-19919,34};
		 
		 ArrayList<Integer> al= new ArrayList<Integer>();
		 
		 for(int i=0; i<array1.length; i++)
		 {
			 al.add(array1[i]);
		 }
		 
		 for(int j=0; j<array2.length; j++)
		 {
			 al.add(array2[j]);
		 }
	
		
		 Collections.sort(al);
		 System.out.println("Ascending Order:" +al);
		 
		 Collections.reverse(al);
		 System.out.println("Descending Order:" +al);
		
		

	}

}
