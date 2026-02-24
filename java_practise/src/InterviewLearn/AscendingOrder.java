package InterviewLearn;

public class AscendingOrder {

	public static void main(String[] args) 
	{
	
		int[] a = {34,97,23,79,12,45};
		
		int m=0;
		
		System.out.print("Ascending Order :");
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
			
			System.out.print( a[i] +" ");
			
		}
		
		System.out.println();
		System.out.println("Small Number:" +a[0]);
		System.out.println("Big Number:" +a[(a.length)-1]);
		
		
		System.out.print("Descending Order :");
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]<a[j])
				{
					m=a[i];
					a[i]=a[j];
					a[j]=m;
					
				}
				
			}
			
			System.out.print( a[i] +" ");
			
		}
		
		
		
	}

}
