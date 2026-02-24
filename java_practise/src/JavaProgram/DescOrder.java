package JavaProgram;

public class DescOrder
{
	
	public static void main(String[] args)
	{
		
		 int[] array = {23,76,12,97,15,77};
		 int m=0;
		 
		 for(int i=0; i<array.length; i++)
		 {
			 for(int j=i+1; j<array.length; j++)
			 {
				 if(array[j]>array[i])
				 {
				 m = array[i];
				 array[i]=array[j];
				 array[j]=m;
				 }
			 }
			 
			 System.out.println(array[i]);
		 }
		 
		 
	      	
		
		
		
		
		
	}

}
