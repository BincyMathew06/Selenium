package selenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class AmazonAddToCart {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		 WebDriver driver=new ChromeDriver();
	      driver.get("https://amazon.in");
	      driver.manage().window().maximize();
	      
	      WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
	      
	      search.sendKeys("iphone",Keys.ENTER);
	      
	     
	      
	     WebElement e= driver.findElement(By.xpath("//span[contains(text(),'Apple iPhone 15 (128 GB) - Black')]"));
	      e.click();
	      //WebElement button= driver.findElement(By.id("add-to-cart-button"));
	      
	      //js.executeScript("arguments[0].scrollIntoView(true);", button);
	      
	      JavascriptExecutor js = (JavascriptExecutor) driver;
         
	      js.executeScript("window.scrollBy(0,1500)", "");
			
	     // js.executeScript("arguments[0].click();", button);
	    
	      
	      //button.click();
	      
	      WebElement e1= driver.findElement(By.xpath("//h4[contains(text()='Added to cart')]"));
	      e.isDisplayed();
	      
	      
	      
	      TakesScreenshot ts=(TakesScreenshot) driver;
	      
	      File targetfile=new File("/Users/bincymathew/eclipse-workspace/SeleniumWebDriver/ScreenShots/new.png");
	      
	      File sourceFile= ts.getScreenshotAs(OutputType.FILE);
	      
	      FileUtils.copyFile(targetfile,sourceFile);

	}

}
