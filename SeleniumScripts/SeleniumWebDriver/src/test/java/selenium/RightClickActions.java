package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;


public class RightClickActions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		driver.manage().window().maximize();
		
		WebElement rightClick= driver.findElement(By.xpath("//span[text()='right click me']"));

		Actions act=new Actions(driver);
		
		act.contextClick(rightClick).build().perform();
		
		//click on copy]
		
		WebElement copy= driver.findElement(By.xpath("//span[text()='Copy']"));
		
		copy.click();
		
		Thread.sleep(2000);
		
		//close alert box
		
		driver.switchTo().alert().accept();
		
		
	}

}
