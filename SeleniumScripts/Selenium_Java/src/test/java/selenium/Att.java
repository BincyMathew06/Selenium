package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Att {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://att.com");
		
		driver.manage().window().maximize();
		
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(3000));
		
		//WebElement connections=driver.findElement(By.xpath("//h1[text()='Great connections start here']"));
		
		//System.out.println(wait.until(ExpectedConditions.visibilityOf
				//(driver.findElement(By.xpath("//h1[text()='Great connections start here']")))).isDisplayed());
		
		System.out.println(wait.until(ExpectedConditions.visibilityOf
				(driver.findElement(By.xpath("//h1[text()='Great connections ']")))).isDisplayed());
		
		 
		//System.out.println(connections.isDisplayed());
		System.out.println("1");
		
		WebElement internetFair=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='btn-primary ' and @aria-label='Order iPhone 16 Pro']")));
		System.out.println("2");
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		System.out.println("3");
		
		js.executeScript("arguments[0].click();",internetFair);
		
		System.out.println("4");
		
     
        WebElement connections1=driver.findElement(By.xpath("//h1[text()='Home internet with our reliable 5G network']"));
        
        System.out.println(connections1.isDisplayed());
        
        System.out.println("5");
        Thread.sleep(3000);
        
        WebElement button2= driver.findElement(By.xpath("//a[@id='heroPanel-Shop-AT-T-Internet-Air-lnk-2452'][@aria-label='Order AT&T Internet Air']"));
        
        button2.click();
        System.out.println("6");
        
        WebElement input=driver.findElement(By.xpath("//input[@id='input-addressInput' and @aria-label='addressInput']"));
        input.sendKeys("12345 Main St Apt A ,Winter Park, FL 32792");
        
        
        WebElement checkbox=driver.findElement(By.xpath("//input[@id='checkbox-:r0:']"));
        
        checkbox.click();
        
        System.out.println(checkbox.isSelected());
        WebElement button3=driver.findElement(By.xpath("//button[@id='Check-availability-btn-7107']"));
        
        button3.click();
        
    
      
      //input[@id='checkbox-:r0:]
		//internetFair.click();
		// Element not interactable    wait
		// No such Element thresd .sleep
		//org.openqa.selenium.ElementClickInterceptedException
		
		
		/*
		 * 
		 * What is Element Click Intercepted Exception?
ElementClickInterceptedException is an exception that occurs when we are trying to perform click 
operation on a web element but the action is intercepted by another element. 
This often means that the intended element is not currently 
interactable because it is covered by another element on the page, such as pop-ups, overlapping elements, etc.
		 */
		

	}

}
