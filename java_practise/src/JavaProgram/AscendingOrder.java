package JavaProgram;

public class AscendingOrder {

	public static void main(String[] args)
	{
	
		int[] array= {20,45,72,12,60};
		int m=0;
		
		for(int i=0; i<5; i++)
		{
			for(int j=i+1; j<5; j++)
			{
				if(array[i]<array[j])
				{
					//array[i]=array[i];
				//}
				//else
				//{
				m=array[i];
				array[i]=array[j];
				array[j]=m;
				}
			}
			System.out.println(array[i]);
		}
		
		
		

	}

}
