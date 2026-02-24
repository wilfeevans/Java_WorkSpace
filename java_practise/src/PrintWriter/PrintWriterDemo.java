package PrintWriter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class PrintWriterDemo {

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		
		FileReader file= new FileReader("C:\\Users\\wilfr\\OneDrive\\Desktop\\abc.txt");
		BufferedReader br= new BufferedReader(file);
		PrintWriter pw= new PrintWriter("C:\\Users\\wilfr\\OneDrive\\Desktop\\sample.txt");
		
		String line= br.readLine();
		while(line!=null)
		{
			pw.println(line);
			line= br.readLine();
		}
		
		br=new BufferedReader(new FileReader("C:\\Users\\wilfr\\OneDrive\\Desktop\\123.txt"));
		line=br.readLine();
		while(line!=null)
		{
			pw.println(line);
			line=br.readLine();
		}
		
		pw.flush();
		pw.close();
		
		System.out.println("File Mergered successfully");
		
		
		
		
		

	}

}
