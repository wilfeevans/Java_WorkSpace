package FIle;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriting {

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		
		File f= new File("C:\\Users\\wilfr\\OneDrive\\Desktop\\properties.txt");
		FileWriter fw= new FileWriter(f,true);
		fw.write(100);
	    char[] ch= {'a','b','c','d'};
		fw.write(ch);
		fw.write("\n");
		fw.flush();
		fw.close();

	}

}
