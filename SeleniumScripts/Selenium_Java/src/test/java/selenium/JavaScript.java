 package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class JavaScript {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

			
			WebDriver driver =new ChromeDriver();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
			
			driver.manage().window().maximize();
			
			driver.get("http://www.amazon.in");
			
			String a= "//a[@id='nav-link-accountList']";
			
			
	        String sign="//span[text()='Sign in']";
	        
	    	WebElement c=driver.findElement(By.xpath(a));
			
			WebElement c1=driver.findElement(By.xpath(sign));
			
			Actions action = new Actions(driver);
			
			//mouseover
			
			action.moveToElement(c).perform();
			
			//c1.click();
			JavascriptExecutor js=(JavascriptExecutor) driver;
			
			//js.executeScript("arguments[0].click();",c1);
			
			String sText1 =  js.executeScript("return document.title;").toString();
			System.out.println("Title is "+sText1);

			
			
			js.executeScript("arguments[0].click();",c1);
			
			
			// Another way
			
			//js.executeScript("document.getElementById('element').click();");
			
			// SendKeys in Javascript
			
			//await driver.wait(until.elementLocated(By.id('myInput')), 5000);

			//js.executeScript("document.getElementById('ap_email_login').value='bincymathew06@gmail.com';");
			
			
			
			//Using Explicit wait
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			
			
			try {
				
			WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("ap_email_login")));
			js.executeScript("arguments[0].value='bincymathew06@gmail.com'", element);
			}
			
			catch (Exception e) {
				
				System.out.println("caught" +e.getMessage());
			}
			
			// to Refresh the browser window
			
						js.executeScript("history.go(0)");
			
			
			//JS
			
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(
				    webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete")
				);
			try {
			WebElement element1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("ap_email_login")));
			js.executeScript("arguments[0].value='bincymathew06@gmail.com'", element1);
			
			}
			
			catch(Exception e) {
				
				System.out.println("Cought 2" +e.getMessage());
			}
			
			// to get innertext of the entire webpage in Selenium
			String sText =  js.executeScript("return document.documentElement.innerText;").toString();
			System.out.println(sText);

			
			// to Refresh the browser window
			
			js.executeScript("history.go(0)");
			
			//to get the domain
			String sText2 =  js.executeScript("return document.domain;").toString();
			System.out.println("Domain is "+sText2);
			
			//to get the URL of our webpage

			String sText3 =  js.executeScript("return document.URL;").toString();
			System.out.println(sText3);
			
			
			//Navigate to new Page
	       js.executeScript("window.location = 'https://www.google.com'");

			

	}

}
