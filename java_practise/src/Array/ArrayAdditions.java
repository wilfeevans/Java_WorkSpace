package Array;

public class ArrayAdditions {

	public static void main(String[] args) 
	{
	    int sum =0;
		
		int[] array1= {1,2,3,4,5};
		int[] array2= {10,11,12,13,14};
		
		for(int i=0; i<5; i++)
		{
			for(int j=0; j<=i; j++)
			{
				sum=array1[i]+array2[j];
				
			}
			
			System.out.println("array[" +i +"]=" + sum     );
		}
		
		
		
		

	}

}
