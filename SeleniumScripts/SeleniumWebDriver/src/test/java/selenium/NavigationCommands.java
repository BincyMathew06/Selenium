package selenium;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class NavigationCommands {

	public static void main(String[] args) throws MalformedURLException {
		// TODO Auto-generated method stub
		

		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		//driver.navigate().to("https://demo.nopcommerce.com");
		
		URL myurl=new URL("https://demo.nopcommerce.com");
		
		driver.navigate().to(myurl);
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		//reloading the page
		
		driver.navigate().refresh();

	}

}
