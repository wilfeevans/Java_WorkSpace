package FIle;

import java.io.File;
import java.io.IOException;

public class FileConcept {

	
	
	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		
		

		File f= new File("D:\\selenium_file.xlsx  ");
		System.out.println(f.exists());
		f.createNewFile();
		System.out.println(f.exists());
		
		
		
		
		
	}

}
