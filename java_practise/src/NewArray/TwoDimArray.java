package NewArray;

import java.util.ArrayList;
import java.util.Iterator;

public class TwoDimArray {

	public static void main(String[] args) 
	{
	    int value;
	    int[][] array=new int[2][3];
		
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
