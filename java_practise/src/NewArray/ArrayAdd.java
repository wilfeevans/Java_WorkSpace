package NewArray;

public class ArrayAdd {

	
	
	public static void main(String[] args) 
	{
		int[] num1= {1,2,3,4,5};
		int[] num2= {11,12,13,14,15};
		
		
		int sum=0;
		for(int i=0; i<num1.length; i++)
		{
			for(int j=0; j<=i; j++)
			{
				sum=num1[i]+num2[j];
				
			}
			
			System.out.println(sum);
			
		}
		
		

	}

}
