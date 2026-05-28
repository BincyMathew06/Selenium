package testNG;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
//import io.github.bonigarcia.wdm.WebDriverManager;


/*
 * Open App
 * test the log
 * Login
 * LogOut
 */


public class OrangeHRMTest {
	
	WebDriver driver;
  
  @Test (priority=1)
	void openapp() throws InterruptedException
	{
	    //WebDriverManager.chromedriver().setup();	
		driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
	}
	
  @Test(priority=2)
	void testLogo() {
		
	  //not able to access driver variable if we create it as local variable or with in the method
	  boolean status =driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	  
	  System.out.println(status);
	  
	  
  }
  
	@Test(priority=3)
	void login() {
		WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		WebElement pwd =mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
		 
		 pwd.sendKeys("admin123");
		 
		 WebElement login =mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));

	      login.click();
	      
	      System.out.println(driver.getTitle());
	}
	
	@Test (priority=4)
	void logout() {
		
		System.out.println("logout from application");
		
		driver.close();
		
	}
}
