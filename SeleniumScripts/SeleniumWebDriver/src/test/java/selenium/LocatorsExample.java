package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.*;


public class LocatorsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver=new ChromeDriver();
		
		/*driver.get("https://opensource-demo.orangehrmlive.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		Boolean Status = driver.findElement(By.name("username")).isDisplayed();
		
		driver.findElement(By.className("oxd-input oxd-input--active")).sendKeys("Admin123");*/
		
		driver.get("https://amazon.in");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Fashion")).click();
		
		driver.findElement(By.partialLinkText("shion")).click();
		
		//driver.findElement(By.id("sobe_d_b_1_7")).click();
		
		//tagname can be same for many elements
		
		//class name for same kind of elements
		
		
		WebElement test=driver.findElement(By.className("nav-a-content"));
		
		System.out.println(test.getText());  //nothing printing
				
				
		
		List<WebElement> headerLinks=driver.findElements(By.className("nav-a-content"));
		
		headerLinks.size();
		
		System.out.println("Total number of header Links "+headerLinks.size());
		
		
        List<WebElement> Links1=driver.findElements(By.tagName("a"));
		
		Links1.size();
		
		System.out.println("Total number of tagname "+Links1.size());
		
		
		// find count all the images
		
		 List<WebElement> images=driver.findElements(By.tagName("img"));
			
		 images.size();
			
		 System.out.println("Total number of images "+images.size());
		 
			
	}

}
