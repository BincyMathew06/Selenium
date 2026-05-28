package selenium;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;


public class WaitCommnads {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		//implicit wait only one time applicable for all the statements
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

		
		//fluent wait has timeout and polling frequency
		
		Wait<WebDriver>  wait=new FluentWait<WebDriver>(driver)
		.withTimeout(Duration.ofSeconds(3))
		.pollingEvery(Duration.ofSeconds(1))
		 .ignoring(NoSuchElementException.class);
		
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
	/*	try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		
		driver.manage().window().maximize();  //maximize the driver window
		
        driver.findElement(By.name("username")).sendKeys("Admin");
        
       // WebElement e=wait.until(driver->{return driver.findElement(By.name("username"));} );
        
        WebElement foo=wait.until(new Function<WebDriver, WebElement>() {
        	public WebElement apply(WebDriver driver) {
        	return driver.findElement(By.name("username"));
        	}
        	});
		
		//Boolean Status = driver.findElement(By.name("username")).isDisplayed();
		
		//driver.findElement(By.className("oxd-input oxd-input--active")).sendKeys("Admin123");
		
		//file upload
		

	}

}
