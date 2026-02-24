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

public class HandlingBrokenLinkss {

	public static void main(String[] args) throws IOException 
	{
	    int brokencount =0;
	    int notbrokencount = 0;
		
	    WebDriver driver = new ChromeDriver();
		driver.get("http://www.deadlinkcity.com/");
		driver .manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		
		for(WebElement link:links)
		{
			String mylink = link.getAttribute("href");
			if(mylink ==null || mylink.isEmpty())
			{
				System.out.println("Link is empty - No need to proceed");
				continue;			
			}
			
			try
			{
			URL url= new URL(mylink);
			HttpURLConnection con= (HttpURLConnection) url.openConnection();
			con.connect();
			
			if(con.getResponseCode()>=400)
			{
				System.out.println("Broken Link: ===>" + url);
				brokencount++;				
			}
			
			else
			{
				System.out.println("Not a Broken Link: ===>" + url);
				notbrokencount++;
			}
		}
			catch(Exception e)
			{
				
			}
			
			
		}
		
		System.out.println(brokencount);
		System.out.println(notbrokencount);
		
	}

}
