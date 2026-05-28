package selenium;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Scoll {

	public static void main(String[] args) {
		
		
	WebDriver driver=new ChromeDriver();
		
				//RemoteWebDriver driver=new ChromeDriver();
				
				driver.get("https://www.amazon.in");  // wait till the page load
				
		       JavascriptExecutor js=(JavascriptExecutor) driver;
		       
		       driver.manage().window().maximize();
		       
		       js.executeScript("window.scrollBy(0,1800)");
		       
		       //bottom of the page
				
		       js.executeScript("window.scrollBy(0,document.body.scrollHeight)");

	}

}
