package Learning;

public class BiggestAndSmallest {

	public static void main(String[] args) 
	{
		int[] value= {12,23,56,10,498,92,15};
		int m=0;
		for(int i=0; i<value.length; i++)
		{
			
		for(int j=i+1; j<value.length; j++)
			{
				if(value[i]>value[j])
				{
					m=value[i];
					value[i]=value[j];
					value[j]=m;
				}
				
			}
			
		}

		System.out.println(m);
	}

}
