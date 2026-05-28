package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		WebDriver driver=new ChromeDriver();
		//driver.get("https://amazon.in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		// get method to launch application url
		
		//https://countries-ofthe-world.com/flags-of-the-world.html"
		
		//driver.get("https://demo.nopcommerce.com/");
		
		//driver.get("https://countries-ofthe-world.com/flags-of-the-world.html");
		
		driver.get("https://testautomationpractice.blogspot.com");
	
		driver.manage().window().maximize();  //maximize the driver window
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
		
		// scroll down the page by pixel number

		js.executeScript("window.scrollBy(0,150)", "");
		
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//scroll down to particular element 
		
		
		WebElement e =driver.findElement(By.xpath("//h2[contains(text(),'Web Table')]"));
		
		js.executeScript("arguments[0].scrollIntoView();", e);
		
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//scroll page till end 
		
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//scroll up start of the page
		
		
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//Scroll horizontally
		
		//System.out.println(js.executeScript("return window.pageXOffset;"));
		
		//js.executeScript("window.scrollBy(0,document.body.scrollWidth)");
		
		driver.close();
		
	}

}
