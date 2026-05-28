 package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class JavaScriptAsync {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

			
			WebDriver driver =new ChromeDriver();
			JavascriptExecutor js=(JavascriptExecutor) driver;
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
			
			
			driver.get("http://www.amazon.in");
			driver.manage().window().maximize();
			
			long startTime = System.currentTimeMillis(); 
			
			
			//js.executeAsyncScript("window.setTimeout(arguments&#20;arguments.length - 1], 10000);"); 
			
			js.executeAsyncScript("window.setTimeout(arguments[arguments.length - 1], 10000);");
			
			//To get the difference current time and start time 
			System.out.println("Wait time: " + (System.currentTimeMillis() - startTime)); 

	}

}
