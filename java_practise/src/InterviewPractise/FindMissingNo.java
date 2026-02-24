package InterviewPractise;

import java.util.HashSet;
import java.util.Set;

public class FindMissingNo {

	public static void main(String[] args) 
	{
	    int[] array = {1,2,4,5,7,10};
	   
	    Set<Integer> set = new HashSet<Integer>();
	    for(int num:array)
	    {
	    	 set.add(num);
	    }
	    
	    int min =array[0];
	    int max = array[array.length -1];
	    
	    for(int i=min; i<=max; i++)
	    {
	    	if(!set.contains(i))
	    	{
	    		System.out.println(i +" ");
	    	}
	    }
	    
	    
	    

	}

}
