package testNG;


import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.AssertJUnit;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;


public class DataProvider1 {
	
	WebDriver driver;
	

	@BeforeClass
	void setUp() {
		
		  
			driver=new ChromeDriver();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			
	}

	@Test (dataProvider="loginData")
	void testLogin(String email ,String pwd) {
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.manage().window().maximize();
		
		WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.findElement(By.name("username")).sendKeys(email);
		
		WebElement password =mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
		 
		password.sendKeys(pwd);
		 
		 WebElement login =mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));

	     login.click();
	     
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	     
	     boolean status =driver.findElement(By.xpath("//img[@alt='client brand banner']")).isDisplayed();
	     
	     if (status) {
	    	 
	    	 Assert.assertTrue(true);
	     }
	     
	     else
	     {
	    	 Assert.fail();
	     }
		
		
	}

	@AfterClass
	void tearDown() {
		
		driver.close();
	}

	@DataProvider(name="loginData" ,indices={0,2})
	Object[][] loginData() {
		
		Object data[][]= {{"Test","Test123"},{"Testing","Test123"},{"Admin","admin123"}};
		return data;
			
	}


}
