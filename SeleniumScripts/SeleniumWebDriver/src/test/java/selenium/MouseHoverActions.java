package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class MouseHoverActions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		driver.get("https://demo.opencart.com/");
		
		driver.manage().window().maximize();
		
		WebElement desktop= driver.findElement(By.xpath("//a[text()='Desktops']"));
		
		WebElement Mac= driver.findElement(By.xpath("//a[text()='Mac (1)']"));
		
		Actions act=new Actions(driver);
		
		//act.moveToElement(desktop).moveToElement(Mac).perform();
		
		//act.moveToElement(desktop).moveToElement(Mac).build().perform();

		//act.moveToElement(desktop).perform();
		
		//act.moveToElement(desktop).moveToElement(Mac).click().build().perform();
		
		// perform alone do the same thing  build no need to call explicitly
		
		//build method create an Action
		//perform method complete an Action
		
		act.moveToElement(desktop).moveToElement(Mac).click().perform();
		
		// if we want to create an action first then perform later 
		

driver.close();
	}

}
