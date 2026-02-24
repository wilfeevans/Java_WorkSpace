package FIle;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileReading {

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		
		File f= new File("C:\\Users\\wilfr\\OneDrive\\Desktop\\properties.txt ");
		FileReader fr=new FileReader(f);
		char[] ch= new char[(int) f.length()];
		fr.read(ch);
		for(char ch1:ch)
		{
			System.out.println(ch1);
		}
		
		
		
				

	}

}
