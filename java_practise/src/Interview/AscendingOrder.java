package Interview;

public class AscendingOrder {

	public static void main(String[] args) 
	{
	    
		int[] array1 = {7483743,85585585,-84844,22452,-216171,332222,-12111119};
		
		int m=0;
		
		for(int i=0 ; i<array1.length; i++)
		{
			for(int j=i+1; j<array1.length; j++)
			{
				if(array1[i]>array1[j])
				{
					m = array1[i];
					array1[i]=array1[j];
					array1[j]= m;
				}
			}
			
			System.out.print(array1[i] + " ");
		}
		
		System.out.println("Small No:" +array1[0]);
		System.out.println("Big No:" +array1[array1.length-1]);

	}

}
