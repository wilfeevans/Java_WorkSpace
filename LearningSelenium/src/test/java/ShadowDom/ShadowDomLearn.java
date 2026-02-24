package ShadowDom;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ShadowDomLearn {

	public static void main(String[] args)
	{
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://books-pwakit.appspot.com/explore");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		SearchContext host = driver.findElement(By.cssSelector("book-app[apptitle=\"BOOKS\"]")).getShadowRoot();
		host.findElement(By.cssSelector("input[id='input']")).sendKeys("Welcome");
		Actions action= new Actions(driver);
		action.sendKeys(Keys.ENTER).build().perform();
		
		
		
		
		
		
		

	}

}
