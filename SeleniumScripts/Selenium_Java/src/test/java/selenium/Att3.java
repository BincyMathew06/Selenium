package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.awt.Color;

public class Att3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://att.com");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		//WebElement e=driver.findElement(By.cssSelector("a.inline-flex[aria-label='AT&T home'][xpath='1']"));
		
		//WebElement e=driver.findElement(By.xpath("(//a[@aria-label='AT&T home'])[2]"));
		
		//e.click();
		//*[name()='path' and contains(@d,'M24.1842 2')]
		
		
		//logo
		//Thread.sleep((3000);
		
		WebElement e=driver.findElement(By.xpath("//*[name()='path' and contains(@d,'M24.1842 2') and @xpath='1']"));
		e.click();

	}

}
