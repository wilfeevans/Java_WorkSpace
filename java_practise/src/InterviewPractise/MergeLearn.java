package InterviewPractise;

import java.util.Arrays;
import java.util.Collections;

public class MergeLearn {

	public static void main(String[] args) 
	{
	
		int[] array1= {23,45,97,37,-12,67,-72};
		int[] array2= {-91,-72,34,12,89,-99};
		int[] array3= {-77,65,62,67,71,-9,-1};
		
		int[] merged= new int[array1.length + array2.length + array3.length];
		
		System.arraycopy(array1,0,merged,0,array1.length);
		System.arraycopy(array2,0,merged,array1.length,array2.length);
		System.arraycopy(array3,0,merged,array1.length+array2.length,array3.length);
		
		Arrays.sort(merged);
		System.out.println(Arrays.toString(merged));
		
		Integer[] arr = Arrays.stream(merged).boxed().toArray(Integer[]::new);
		Arrays.sort(arr,Collections.reverseOrder());
		System.out.println(Arrays.toString(arr));
		
		
		
		
		
		

	}

}
