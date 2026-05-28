package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;




/*
 * Provide string search selenium
 * count number of links
 * clik on each link using for loop
 * get windowID for every browser
 * close the specific brwser
 */

public class Assignment1 {

	public static void main(String[] args) {

		
		WebDriver driver=new ChromeDriver();
		//driver.get("https://amazon.in");
		
		// get method to launch application url
		
		driver.get("https://testautomationpractice.blogspot.com");
		
		
		driver.manage().window().maximize();  //maximize the driver window
		

		
		WebElement m=driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']"));
		m.sendKeys("selenium");
		m.sendKeys(Keys.ENTER);
		

	}

}
