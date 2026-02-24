package DatePicker;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSourceType;

public class ShowPickerLearner {

	public static void main(String[] args) throws InterruptedException 
	{
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_input_date");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	    WebElement myframe= driver.findElement(By.xpath("//iframe[@id=\"iframeResult\"]"));
		driver.switchTo().frame(myframe);
		Thread.sleep(5000);
		
		WebElement text= driver.findElement(By.xpath("/html/body/form/label"));
		System.out.println(text.getText());
		
		WebElement ele=driver.findElement(By.xpath("//form//input[@type='date']"));
		ele.sendKeys("04");
		ele.sendKeys("04");
		ele.sendKeys("1982");		
		
		/*
		// Set value using JS with correct yyyy-MM-dd format
       ((JavascriptExecutor)driver).executeScript(
    	"var s= Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype,'value').set;" +
         "s.call(arguments[0],'1983-05-05');"+
    	 "arguments[0].dispatchEvent(new Event('input',{bubbles:true}));" +
    	 "arguments[0].dispatchEvent(new Event('change',{bubbles:true}));",ele  
    		   );
    		   */
		

	}

}
