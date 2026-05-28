package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class KeyBoardActions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://text-compare.com");
		
		System.out.println("ho");
		
		driver.manage().window().maximize();
		
// ctr a ctr c tab ctr v
		
		WebElement textArea =driver.findElement(By.id("inputText1"));
		
		textArea.sendKeys("Hello");
		
		Actions act=new Actions(driver);
		
		//cmd + A
		
		act.keyDown(Keys.COMMAND).sendKeys("A").keyUp(Keys.COMMAND).perform();
		
		//cmd +c
		
		act.keyDown(Keys.COMMAND).sendKeys("C").keyUp(Keys.COMMAND).perform();
		
		
		//tab
		
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		//cmd+V
		
		act.keyDown(Keys.COMMAND).sendKeys("V").keyUp(Keys.COMMAND).perform();
		
		
		driver.close();
		

	}

}
