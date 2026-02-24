package NewArray;

public class TwoDimArrays {

	public static void main(String[] args) 
	{
	
		int[][] array=new int[2][];
		
		array[0] = new int[3];
		array[1]= new int[5];
		
		for(int i=0; i<array.length; i++)
		{
			for(int j=0; j<array[0].length; j++)
			{
				array[i][j]= (int) (Math.random()*1000);
				System.out.println(array[i][j]);	
			}
			
				
		}
		
		
		

	}

}
