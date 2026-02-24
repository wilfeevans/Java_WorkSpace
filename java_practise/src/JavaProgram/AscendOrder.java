package JavaProgram;

public class AscendOrder {

	public static void main(String[] args) 
	{
	
		int[] a= {23,15,75,45,19,92};
		int m =0;
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
			
				if(a[i]>a[j])
				{
					m = a[i];
					a[i] = a[j];
					a[j] = m;
				}
					
			}
		  
					
		}
		
		System.out.println("Ascending Order:");
		for(int num: a)
		{
			System.out.print(num + " ");
		}
		System.out.println();
		System.out.println("Smallest Value :" + a[0]);
		System.out.println("Biggest Value:" + a[(a.length)-1]);

	}

}
