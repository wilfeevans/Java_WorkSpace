package NewArray;

public class AscendingOrder {

	public static void main(String[] args)
	{
	
		int[] array= {34,76,12,45,90,24};
		int m=0;
		
		for(int i=0; i<6; i++)
		{
			for(int j=i+1; j<6; j++)
			{
				if(array[i]>array[j])
				{
					m=array[i];
					array[i]=array[j];
					array[j]=m;
				}
				
			}
			
			System.out.println(array[i]);
		}
		
		
		

	}

}
