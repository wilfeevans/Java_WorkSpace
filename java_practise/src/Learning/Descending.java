package Learning;

public class Descending {

	public static void main(String[] args) 
	{
		

	//Big to small
	
	int[] value= {56,23,78,12,97,15};
	
	int m;
	int i;
	for(i=0; i<value.length; i++)
	{
		for(int j=i+1; j<value.length; j++)
		{
			if(value[i]<value[j])
			{
				m=value[j];
				value[j]=value[i];
				value[i]=m;
			}
			
			
		}
		
		System.out.println(value[i]);
	}
	

	}
}
