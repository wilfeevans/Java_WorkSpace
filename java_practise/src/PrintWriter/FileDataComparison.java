package PrintWriter;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class FileDataComparison {

	public static void main(String[] args) throws IOException 
	{
	
		PrintWriter pw1= new PrintWriter("C:\\Users\\wilfr\\OneDrive\\Desktop\\sample456.txt");
		
		
		File f1= new File("C:\\Users\\wilfr\\OneDrive\\Desktop\\abc.txt");
		File f2= new File("C:\\Users\\wilfr\\OneDrive\\Desktop\\123.txt");
		BufferedReader br1= new BufferedReader(new FileReader(f1));
	    
	    
	       
	   String s1= br1.readLine();
	   while(s1!=null)
		{
		   boolean available=false;
		   BufferedReader br2= new BufferedReader(new FileReader(f2));
		   String s2= br2.readLine();
		   
		   while(s2!=null)
		   {
			   if(s1.equals(s2))
		       {
				   available=true;
				   break;
			   }
			   s2=br2.readLine();
			}
		   
		   if(available==false)
		   {
			   pw1.println(s1);
			    
		    } 
			   s1=br1.readLine();
		   }
		   
		   
	   pw1.flush(); 
	   
	   System.out.println("File completed");
	   
	   
	}
	
}
	   
	   
	   
	    