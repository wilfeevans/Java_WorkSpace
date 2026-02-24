package Learning;

public class LearnAscending {

	public static void main(String[] args) 
	{
	
		int[] value= {12,10,56,79,45,99};
		
		int m=0;
		
		for(int i=0; i<value.length; i++)
		{
			for(int j=i+1;j<value.length; j++)
			{
		         if(value[i]>value[j])
		         {
		        	 m=value[i];
		        	 value[i]=value[j];
		        	 value[j]=m;
		         }
				
			}
			
			System.out.print(value[i] + " ");
		}
		
		int large = value.length; 
		System.out.println("Large No:" + value[large-1]);
		

	}

}
