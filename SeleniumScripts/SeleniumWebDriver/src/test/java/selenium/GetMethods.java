package selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class GetMethods {

	public static void main(String[] args) {
		
	
	WebDriver driver=new ChromeDriver();
	//driver.get("https://amazon.in");
	
	// get method to launch application url
	
	driver.get("https://demo.nopcommerce.com");
	driver.manage().window().maximize();  //maximize the driver window
	
	//title of the web page
	System.out.println(driver.getTitle());
	
	//title of the web page
	System.out.println(driver.getCurrentUrl());
	
	//title of the web page
	System.out.println(driver.getPageSource());
	
	System.out.println(driver.getWindowHandle());
	try {
	driver.get("https://opensource-demo.orangehrmlive.com/");
		Thread.sleep(5000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	System.out.println(driver.getWindowHandle());
	
	String window=driver.getWindowHandle();
	System.out.println(window);
	
	driver.findElement(By.partialLinkText("OrangeHRM")).click();
	
	// No such element exception  synchronization issue add wait time
	
	// window id are unique
	
	Set<String> window2= driver.getWindowHandles();

	System.out.println(window2);
	
	for(String i: window2)
	{
		System.out.println(i);
	}
	
	//driver is in still in first browser
	
	driver.switchTo();
	
	
	driver.close();
	

	}

}
