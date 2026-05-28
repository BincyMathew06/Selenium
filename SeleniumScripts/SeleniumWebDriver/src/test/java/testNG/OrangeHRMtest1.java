package testNG;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//import io.github.bonigarcia.wdm.WebDriverManager;


//@Listeners(testNG.ListenerExample1.class)
public class OrangeHRMtest1 {
	
	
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
		  
		  Assert.assertEquals(status,true);
		  
		  
	  }
	  
	  @Test(priority=3)
		void tesURL() {
			
			System.out.println(driver.getCurrentUrl());
			//Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/logindd");
		  
	  }
	  
	  @Test(priority=4, dependsOnMethods= {"tesURL"})
	  
	  void tesHomePageTitle() {
			
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			System.out.println(driver.getTitle());
			  Assert.assertEquals(driver.getTitle(),"OrangeHRM");
		  
	  }
	  
	  
	  @Test (priority=5)
	
		void login() {
			WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(5));
			driver.findElement(By.name("username")).sendKeys("Admin");
			
			WebElement pwd =mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
			 
			 pwd.sendKeys("admin123");
			 
			 WebElement login =mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));

		      login.click();
		      
		      System.out.println(driver.getTitle());
		}
		
		@Test (priority=6)
		void tearDown() {
			
			System.out.println("logout from application");
			
			driver.quit();
			
		}

}
