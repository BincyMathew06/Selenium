package selenium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class AlertsorPopups {
	
	//Alerts are not web elements , we can not inspect

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver=new ChromeDriver();
		//driver.get("https://amazon.in");
		
		// get method to launch application url
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		
		driver.manage().window().maximize();
		
		
		//normal alert  with ok button
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		
		Thread.sleep(1000);
		
		//driver.switchTo().alert().accept();
		
		Alert myalert=driver.switchTo().alert();
		
		System.out.println(myalert.getText());
		
		myalert.accept();
		
		//confirmation alert
		
		
		
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		
		Thread.sleep(1000);
		
        Alert myalert1=driver.switchTo().alert();
		
		System.out.println(myalert1.getText());
		
		myalert1.accept();
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(1000);
       Alert myalert2=driver.switchTo().alert();
		System.out.println(myalert2.getText());
		
		myalert2.dismiss();
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(1000);
		
		driver.switchTo().alert().accept();
		//driver.switchTo().alert().dismiss();

		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Thread.sleep(1000);
		
		
		Alert myalert3=driver.switchTo().alert();
		myalert3.sendKeys("Hai");
		System.out.println(myalert3.getText());
		myalert3.accept();
	
		
	}

}
