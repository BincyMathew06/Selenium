package testNG;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;

import org.testng.annotations.Parameters;



public class ParallelTesting {
	
	WebDriver driver;
	

	@BeforeClass
	@Parameters({"browser"})
	
	void setUp(String br) throws InterruptedException {
		
		   switch (br) {
		   
		   case "chrome":
	
		   driver=new ChromeDriver();
           break;
           
		   case "safari":

		   System.out.println("HaHA");
		   driver=new SafariDriver();
		
		   System.out.println("ha"); 
           break;
           
		   default : System.out.println("invalid browser"); 
           return;  //will exit from entire method
			   
		   }
		

			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.get("https://opensource-demo.orangehrmlive.com/");
			driver.manage().window().maximize();
			Thread.sleep(5000);
			
	}
	
	@Test(priority=1)
	void testLogo() {
		
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
	  //not able to access driver variable if we create it as local variable or with in the method
	  boolean status =driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	  
	  Assert.assertEquals(status,true);
	  
	  
  }
	
	@Test(priority=2)
	void tesTitle() {
		

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		  Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	  
  }

	@Test(priority=3)
	void tesURL() {
		
		System.out.println(driver.getCurrentUrl());
		Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  
  }
	
	@AfterClass 
	void logout() {
		
		System.out.println("logout from application");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.close();
		
	}
}
