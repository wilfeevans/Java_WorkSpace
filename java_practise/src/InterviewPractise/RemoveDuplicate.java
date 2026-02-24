package InterviewPractise;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicate {

	public static void main(String[] args)
	{
	
		 int[] array= {23,67,34,97,24,67};
		 
		  Set<Integer> set= new HashSet<Integer>();
		  for(int s: array)
		  {
			   set.add(s);
		  }
		  
		  System.out.println(set);
		  
		  int[] result =Arrays.stream(array).distinct().toArray();
		  System.out.println(Arrays.toString(result));

	}

}
