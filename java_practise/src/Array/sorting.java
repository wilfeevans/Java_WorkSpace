package Array;

public class sorting {

	public static void main(String[] args)
	{
		
		int[]  array= new int[5];
		
		array[0]=20;
		array[1]=7;
		array[2]=25;
		array[3]=15;
		array[4]=9;	
		int m=0;
		
		for(int i=0; i<5; i++ )
		{
			   
			
			for(int j=i+1; j<5;j++)
		{
									
				if(array[i]>array[j])
				{
					array[i]=array[i];
				}
				else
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
