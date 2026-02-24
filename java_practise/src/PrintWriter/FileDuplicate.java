package PrintWriter;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class FileDuplicate {

	public static void main(String[] args) throws IOException
	{
		PrintWriter pw1= new PrintWriter("C:\\Users\\wilfr\\OneDrive\\Desktop\\sample4563.txt ");
		FileReader f1= new FileReader("C:\\Users\\wilfr\\OneDrive\\Desktop\\abc.txt");
		BufferedReader br1= new BufferedReader(f1);
		String s1=br1.readLine();
			
		while(s1!=null)
		{
			boolean available=false;
			FileReader f2= new FileReader("C:\\Users\\wilfr\\OneDrive\\Desktop\\sample4563.txt");
			BufferedReader br2= new BufferedReader(f2);
			String s2=br2.readLine();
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
				pw1.flush();
			}
			
			s1=br1.readLine();
			
		}
		
		
		
		System.out.println("File Created Successfully");
		
		

	}

}
