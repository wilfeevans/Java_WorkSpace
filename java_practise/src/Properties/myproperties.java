package Properties;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class myproperties {

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub

		Properties p=new Properties();
		FileInputStream fis=new FileInputStream("C:/Users/wilfr/OneDrive/Desktop/properties.txt");
		p.load(fis);
		String s= p.getProperty("username");
		System.out.println(s);
		p.setProperty("emp_nos", "61443");
		
		
		FileOutputStream fos= new FileOutputStream("C:/Users/wilfr/OneDrive/Desktop/properties.txt ");
		//p.setProperty("emp_no", "61425");
		p.store(fos, "Comments");
		
		
		
		
		
		
		
	}

}
