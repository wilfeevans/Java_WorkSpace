package BrokenURL;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HanldingBrokenLinks {

	public static void main(String[] args) throws IOException 
	{
		int brokenlinkCount =0;
		int notbrokenlinkCount =0;
	
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
	    List<WebElement> links = driver.findElements(By.tagName("a"));
		for(WebElement link: links)
		{
		    String mylink = link.getAttribute("href");
			if(mylink==null || mylink.isEmpty())
			{
				System.out.println("Link is null or empty - So no need to check");
				continue;
			}
	  try
	  {
			
			
			URL url= new URL(mylink);
			HttpURLConnection con = (HttpURLConnection) url.openConnection();
			con.connect();
			
			if(con.getResponseCode()>=400)
			{
				System.out.println("Broken Link ====>" +url);
				brokenlinkCount++;
			}
			
			else
			{
				System.out.println("Not Boken Link =>" + url);
				notbrokenlinkCount++;
			}   
			}
	   catch(Exception e)
	  {
		   
	  }
	  
	  
			
				
			
		}
		
		
		System.out.println("Broken Link Count:" + brokenlinkCount);
		System.out.println("Not Broken Link Count:" + notbrokenlinkCount);

	}

}
