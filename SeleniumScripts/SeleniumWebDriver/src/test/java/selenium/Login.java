package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		 driver.findElement(By.name("username")).sendKeys("Admin");
		 
		 WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(5));
		 
		 WebElement pwd =mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
		 
		 pwd.sendKeys("admin123");
		 
		 WebElement login =mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));

	      login.click();

	}

}
