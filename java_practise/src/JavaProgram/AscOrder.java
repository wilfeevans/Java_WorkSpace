package JavaProgram;

public class AscOrder {

	public static void main(String[] args)
	{
	
		int[]  value = {23,76,12,90,29,67,37,99};
        
		int m=0;
		int i=0;
		int j=i+1;
		System.out.println("Ascending Order");
		for(i=0; i<value.length; i++)
		{
			for(j=i+1; j<value.length; j++)
			{
				if(value[i] >= value[j])
				{
					m = value[i];
					value[i] = value[j];
					value[j] = m;
				}
			
			}
			
			System.out.print(value[i] + " ");
			
		}
		
		System.out.println();
		System.out.println("Large No:"+ value[value.length-1]);
		System.out.println();
		System.out.println("Descending Order");
		for(i=0; i<value.length; i++)
		{
			for(j=i+1; j<value.length; j++)
			{
				if(value[i] <= value[j])
				{
					m = value[i];
					value[i] = value[j];
					value[j] = m;
				}
			
			}
			
			System.out.print(value[i] + " ");
						
		}
		
		System.out.println();    
		System.out.println("Small No:"+ m);
		
		}
		
		
		

	}


