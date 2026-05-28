package selenium;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;



public class OpenLinkInNewTab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://demo.nopcommerce.com");
		
		driver.manage().window().maximize();
		
		WebElement register=driver.findElement(By.xpath("//a[contains(text(),'Register')]"));
		
		//register.click();
		
		Actions act=new Actions(driver);
		
		//COmmand +Registration Link
		
		act.keyDown(Keys.COMMAND).click(register).keyUp(Keys.COMMAND).perform();
		
		Set <String> ids1=driver.getWindowHandles();
		
	   //conver to arraylist
		
		List<String> ids=new ArrayList (driver.getWindowHandles());
		
		driver.switchTo().window(ids.get(1));  //switch to registrayion page
		
		driver.findElement(By.xpath("//input[@id='FirstName'")).sendKeys("Test");
		
		// Home Page
		
		driver.switchTo().window(ids.get(0));
		
		driver.findElement(By.xpath("//input[@id='FirstName'")).sendKeys("Test");
		
		
		
	}

}
