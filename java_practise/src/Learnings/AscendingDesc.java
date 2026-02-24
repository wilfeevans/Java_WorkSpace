package Learnings;

public class AscendingDesc {

	public static void main(String[] args) 
	{
	
		int[] a= {12,45,34,24,97,78,56};
		
		int m=0;
		
		for(int i=0; i<a.length; i++)
		{
			   
			for(int j=i+1; j<a.length; j++)
			{
				  if(a[i]>a[j])
				  {
					  m=a[i];
					  a[i]=a[j];
					  a[j]=m;
				  }
				
			}
			
			System.out.println(a[i]);
			
		}
		
		
		System.out.println("The Smallest Number is:" +a[0]);
		System.out.println("The Biggest Number is:" +a[a.length-1]);
		
		

	}

}
