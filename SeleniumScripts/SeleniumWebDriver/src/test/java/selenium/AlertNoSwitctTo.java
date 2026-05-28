package selenium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class AlertNoSwitctTo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	
		WebDriver driver=new ChromeDriver();
		//driver.get("https://amazon.in");
		
		// get method to launch application url
		
		
		WebDriverWait mywait=new  WebDriverWait(driver,Duration.ofSeconds(2));
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		
		driver.manage().window().maximize();
		
		
		//normal alert  with ok button
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		
		Thread.sleep(3000);
		
		Alert myalert=mywait.until(ExpectedConditions.alertIsPresent());
		System.out.println(myalert.getText());	
		myalert.accept();

	}

}
