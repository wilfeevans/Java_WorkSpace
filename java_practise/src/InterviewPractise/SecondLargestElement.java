package InterviewPractise;

public class SecondLargestElement {

	public static void main(String[] args)
	{
	  
		 int[] array = {12,97,15,79,24,92,79,45};
		 
		 int m =0;
		 for(int i=0; i<array.length; i++)
		 {
			 for(int j=i+1; j<array.length; j++)
			 {
				 if(array[i]<array[j])
				 {
					 m=array[i];
					 array[i]=array[j];
					 array[j]= m;
					 		 
					 
				 }
				 
				 
				 
			 }
			 
			 System.out.print(array[i] +" ");
		 }
		 
		System.out.println();
		System.out.println("Second Largest Number :" + array[1]);
		

	}

}
