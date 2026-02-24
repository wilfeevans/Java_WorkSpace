package Array;

public class arrayaddition {

	public static void main(String[] args) 
	{
	
		int[] array1= { 1,2,3,4,5};
		int[] array2= {11,12,13,14,15};
		
		for(int i=0; i<5; i++)
		{
			for(int j=i; j<=i; j++)
			{
			int sum= array1[i]+ array2[j];
			 array1[i]=sum;
				
			}
			
			System.out.println("array"+"[" + i +"]"+ "=" + array1[i]);
		}
		
		
		

	}

}
