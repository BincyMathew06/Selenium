package SeleniumMaven.SeleniumMaven;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        //ChromeOptions chromeOptions = new ChromeOptions();

        //String browserVersion="126.0.6478.127";
		//chromeOptions.setBrowserVersion(browserVersion);
        
        System.setProperty("webdriver.chrome.driver" , "ChromeDriver/chromedriver.exe");
        
        //Launch Browser

		//ChromeDriver  driver=new ChromeDriver();
		
		WebDriver  driver=new ChromeDriver();
		
		//driver.get("http://www.amazon.in");
		//driver.navigate().to("http://www.amazon.in");
		
		driver.navigate().to("http://www.amazon.in");
        String a= "//a[@id='nav-link-accountList']";
		
        String sign="//span[text()='Sign in']";
        
    	WebElement c=driver.findElement(By.xpath(a));
		
		WebElement c1=driver.findElement(By.xpath(sign));
		
		Actions action = new Actions(driver);
		
		//mouseover
		
		action.moveToElement(c).perform();
		
		c1.click();
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		String email="//input[@id='ap_email_login']";
		
		WebElement c2=driver.findElement(By.xpath(email));
		c2.sendKeys("bincymathew06@gmail.com");
		
		String Cont="//input[@class='a-button-input']";
		
		WebElement c3=driver.findElement(By.xpath(Cont));
		
		c3.click();
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		String pwd="//input[@id='ap_password']";
		
       WebElement c4=driver.findElement(By.xpath(pwd));
       
       c4.sendKeys("kuttapy77");
        
       WebElement c5=driver.findElement(By.id("signInSubmit"));
       
		c5.click();
				
		//WebElement c =driver.findElement(By.xpath("//span[text()='Sign in']"));
		//c.click();
		
		//driver.close();
    }
}
