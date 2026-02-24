package FIle;

import java.io.File;
import java.io.IOException;

public class Filelisting {

	public static void main(String[] args) throws IOException
	{
		// TODO Auto-generated method stub
		
		int count=0;
		File f=new File("C:\\Users\\wilfr\\OneDrive\\Desktop\\Back Up -Maria Mini");
		f.createNewFile();
		
		String[] s=f.list();
		for(String s1:s)
		{
			File f1= new File(f,s1);
			if(f1.isFile())
			{
				count++;
				System.out.println(s1);
			}
			
			
		}
		System.out.println("Total file:" + count);
		

	}

}
