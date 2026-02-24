package AsListLearn;

import java.util.Arrays;
import java.util.List;

public class AsListLearning {

	public static void main(String[] args)
	{
	
		  int[] array= {23,76,12,53,97,15};
		  
		    List<Integer> list=Arrays.stream(array)
		    		.boxed()
		    		.toList();
		    
		      		
		  
			  System.out.print(list);
	}

}
