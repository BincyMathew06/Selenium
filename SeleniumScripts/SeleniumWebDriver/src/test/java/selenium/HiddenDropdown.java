package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class HiddenDropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
		
		WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(5));
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		driver.manage().window().maximize();  //maximize the driver window
		
		WebElement username= mywait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		
		//identification of webelement is inclusive in explicit wait
		
		username.sendKeys("Admin");
		
        WebElement pwd =mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
		
		//identification of webelement is inclusive in explicit wait
		
        pwd.sendKeys("admin123");
        

        //button[normalize-space()='Login']
	

        WebElement login =mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));

       login.click();
       
       Thread.sleep(5000);
       
       driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();
       
       //check again job title dropdown  Session 37
       
       //select single option
       Thread.sleep(5000);
       driver.findElement(By.xpath("//div[@role='option'][normalize-space()='-- Select --']")).click();
       
       
       //select count of options
       
       //printing options in the console window
       
       
       
       
       

	}

}
