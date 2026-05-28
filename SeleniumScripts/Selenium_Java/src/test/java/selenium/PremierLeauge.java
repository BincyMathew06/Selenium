package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PremierLeauge {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.premierleague.com/");
		
		WebElement e= driver.findElement(By.xpath("span[text()='Premier League']"));
		
		Actions a=new Actions(driver);
		
	    a.moveToElement(e);

	}

}
