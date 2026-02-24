package Interview;

import java.util.Arrays;
import java.util.Collections;

public class MergingArrays {

	public static void main(String[] args)
	{
	
		int[] array1 = {-435355353,674646464,774888,-7373737,6773733,-636363};
		int[] array2 = {-5464646,929292,626262,19192,-44884};
		int[] array3 = {-3793,93993,74474,-7383,848484};
		
		int[] merged = new int [array1.length +array2.length + array3.length];
		
		//Array 1
		System.arraycopy(array1, 0, merged, 0,array1.length);
		
		//Array 2
		System.arraycopy(array2, 0, merged, array1.length,array2.length);
		
		
		//Array 3
		System.arraycopy(array3, 0, merged, array1.length+array2.length,array3.length );
		
		//int[] merge = Arrays.toString(merged);
		
		//System.out.println(merged.length);
		//System.out.println(Arrays.toString(merged));
		
		Arrays.sort(merged);
		System.out.println(Arrays.toString(merged));
		
		String a = Arrays.toString(merged);
		
		Integer[] arr = Arrays.stream(merged).boxed().toArray(Integer[]::new);
		Arrays.sort(arr,Collections.reverseOrder());
		System.out.println(Arrays.toString(arr));
		
		
		

	}

}
