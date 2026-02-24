package BrokenURL;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingBrokenURL {

	public static void main(String[] args) 
	{
	
		int brokenlinkCount = 0;
		
		WebDriver driver= new ChromeDriver();
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//Getting href - href from the dom
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
				
		  for(WebElement link: links)
		  {
			String mylinks = link.getAttribute("href");
		  		  
		  if(mylinks == null || mylinks.isEmpty())
		  {
			  System.out.println("href is null or empty - So no need to check");
			  continue;
		  }
		  
		  try
		  {
		  URL url= new URL(mylinks);
		  HttpURLConnection con=  (HttpURLConnection) url.openConnection();
		  con.connect();
		  
		  if(con.getResponseCode()>=400)
		  {
			  System.out.println("Broken Links: ===>" + url);
			  brokenlinkCount++;
		  }
		  else
		  {
			  System.out.println("Not a broken link ==>" +url);
		  }
		  }
		  
		  catch(Exception e)
		  {
			  //System.out.println(e);
		  }
		  
		  }
		  
		  System.out.println("Broken Link Count:" +brokenlinkCount);
		  
		
		
		}

}
