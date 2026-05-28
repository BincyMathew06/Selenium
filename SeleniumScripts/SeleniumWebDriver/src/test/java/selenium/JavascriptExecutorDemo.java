package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class JavascriptExecutorDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
		
		//ChromeDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com");
		
		System.out.println("ho");
		
		// open in new Tab
		
		driver.manage().window().maximize();
		
		
		//driver.findElement(By.xpath("//input[@id='name']")).sendKeys("test");

		WebElement inputbox=driver.findElement(By.xpath("//input[@id='name']"));
		

		JavascriptExecutor js= (JavascriptExecutor)driver;
		
		// this will work with out typecasting
		
		/*ChromeDriver driver=new ChromeDriver();
		
		JavascriptExecutor js= driver;*/
		
		//alternate of sendkeys
		
		
		js.executeScript("arguments[0].setAttribute('value', 'john')", inputbox);
		
		System.out.println("hoo");
		
		//alternate of click action
		
		WebElement radiobtn=driver.findElement(By.id("male"));
		
		js.executeScript("arguments[0].click()", radiobtn);

	}

}
