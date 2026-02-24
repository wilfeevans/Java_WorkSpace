package JavaProgram;

public class BiggerOrSmaller {

	public static void main(String[] args)
	{
	
		int[] value= {23,78,65,15,92,10};
		int m=0;
		for(int i=0; i<value.length; i++)
		{
			for(int j=i+1; j<value.length; j++)
			{
			    if(value[j]<value[i])
			    {
			    	m=value[i];
			    	value[i]=value[j];
			    	value[j] = m;
			    }
		
			    
			}
			
			System.out.println(value[i]);
		}

        System.out.println("Bigger value:" +m);
	}

}
