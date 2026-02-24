package DatePickJavaScript;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickers {

	public static void main(String[] args) 
	{
	
		WebDriver driver = new ChromeDriver();
		//driver.get("https://testautomationpractice.blogspot.com/");
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	  // WebElement ele= driver.findElement(By.xpath("//*[@id=\"start-date\"]"));
		driver.switchTo().frame(0);
		WebElement ele=driver.findElement(By.xpath("//*[@id=\"datepicker\"]"));
	   ((JavascriptExecutor)driver).executeScript("arguments[0].value='04/04/1982';",ele);
	   ((JavascriptExecutor)driver).executeScript("dispatchEvent(new Event('change',{bubble=true}));",ele);
	   		
		
	}

}
