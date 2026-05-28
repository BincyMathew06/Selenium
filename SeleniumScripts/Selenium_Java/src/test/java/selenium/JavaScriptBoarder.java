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


public class JavaScriptBoarder {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		
			
			WebDriver driver =new ChromeDriver();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
			
			driver.manage().window().maximize();
		
			
			 driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		     
		     WebElement input =driver.findElement(By.xpath("//input[@id='name']"));
		     
		     WebElement input2 =driver.findElement(By.xpath("//button[@id='mousehover']"));
		     
		     //addBoarderLine(input2, driver);
		     //scrollToElement(input2, driver);
		     //scrollToElement(input, driver);
		     
		     
		     addBoarderLine(input, driver);
		     scrollToElement(input, driver);
		     
		    // ElementClick(input, driver);
		     
		     sendKeys(driver);

	}

	
	public static void addBoarderLine(WebElement element , WebDriver driver) {
		
		
		  JavascriptExecutor js=(JavascriptExecutor) driver;
		  
		  js.executeScript("arguments[0].style.border='3px solid red'", element);
		
	}
	
	public static void scrollToElement(WebElement element , WebDriver driver) throws InterruptedException {
		
		
		  JavascriptExecutor js=(JavascriptExecutor) driver;
		  
		  //js.executeScript("arguments[0].scrollIntoView();'", element);
		  
		  //Working
		  
		 js.executeScript("arguments[0].scrollIntoView(true);", element);
		 
		 Thread.sleep(3000);
		  
		  js.executeScript("arguments[0].scrollIntoView(false);", element);
		
	}
	
	public static void ElementClick(WebElement element , WebDriver driver) {
		
		
		  JavascriptExecutor js=(JavascriptExecutor) driver;
		  
		  js.executeScript("arguments[0].click();'", element);
		
	}
	
	
	public static void sendKeys( WebDriver driver) {
		
		
		  JavascriptExecutor js=(JavascriptExecutor) driver;
		  
		  //js.executeScript("arguments[0].click();'", element);
		  
		  js.executeScript("document.querySelector('#name').value='Bincy'");
		
	}
	
}
