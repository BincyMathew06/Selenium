package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class DoubleClickActions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		
		System.out.println("ho");
		
		driver.manage().window().maximize();
		
		//WebElement field1= driver.findElement(By.id("field1"));
		
		//iframe[@id='iframeResult']
		
		//swith to frame
		
		driver.switchTo().frame("iframeResult");
		
		System.out.println(driver.getTitle());
		
		
		//WebElement field1 =mywait.until(ExpectedConditions.visibilityOfElementLocated(By.id("field1")));
		
		WebElement field1= driver.findElement(By.id("field1"));
		
		field1.clear();
		
		field1.sendKeys("Hai");
		
		WebElement field2= driver.findElement(By.id("field2"));
		
		WebElement copy= driver.findElement(By.xpath("//button[text()='Copy Text']"));

		Actions act=new Actions(driver);
		
		act.doubleClick(copy).build().perform();
		
		System.out.println("hmm"+field1.getText());  // no inner text so don't use this
		
		field1.getAttribute("value");
		
		System.out.println(field1.getAttribute("value"));
		
		//validation filed1 and 2 are same
		
		if (field1.getAttribute("value").equals("Hai")) {
			System.out.println("copied");
		}
		else
		{
			
			System.out.println("Not copied");
		}
		
		

	}

}
