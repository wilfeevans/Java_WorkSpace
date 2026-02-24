package Learning;

public class AscOrder {

	public static void main(String[] args)
	{
	
		int[]  array= {24,76,97,34,92,91,34,67};
		int m=0;
		
		for(int i=0; i<array.length; i++)
		{
			for(int j=i+1; j<array.length; j++)
			{
				if(array[i]<array[j])
				{
					m = array[i];
					array[i] = array[j];
					array[j] = m;
				}
				
				
			}
			
		     	System.out.println(array[i]);
			
		}
		
				
		
		
		
		

	}

}
