package selenium;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class ZoomIn {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
		//driver.get("https://amazon.in");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		//driver.get("https://testautomationpractice.blogspot.com");
		
		driver.get("https://demo.nopcommerce.com/");
		
	//maximize the driver window
		
		
		
		driver.manage().window().minimize();
		
		Thread.sleep(1000);
		
		driver.manage().window().maximize();  
		
        JavascriptExecutor js= (JavascriptExecutor)driver;
		
		
		js.executeScript("document.body.style.zoom='50%'");
		Thread.sleep(1000);
		
		js.executeScript("document.body.style.zoom='80%'");
		
		js.executeScript("document.body.style.zoom='20%'");
		
		

	}

}
