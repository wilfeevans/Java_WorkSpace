package Learning;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ArraySorting {

	public static void main(String[] args) 
	{
	
		int[] value= {31,12,52,15,72,27,73,24};
		
		Arrays.sort(value);
		
		// you can use this method also to sort in ascending order
		//System.out.println(Arrays.toString(value));
		
		for(Integer val:value)
		{
			System.out.print(val +"  ");
		}

	}

}
