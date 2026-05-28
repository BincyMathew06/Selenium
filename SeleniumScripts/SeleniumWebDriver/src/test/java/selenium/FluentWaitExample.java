package selenium;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;


public class FluentWaitExample {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		//implicit wait only one time applicable for all the statements
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

		
		driver.get("https://opensource-demo.orangehrmlive.com/");
	/*	try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		
		driver.manage().window().maximize();  //maximize the driver window
		
        driver.findElement(By.name("username")).sendKeys("Admin");
		
		//Boolean Status = driver.findElement(By.name("username")).isDisplayed();
		
		//driver.findElement(By.className("oxd-input oxd-input--active")).sendKeys("Admin123");
		
        Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
        		.withTimeout(Duration.ofSeconds(30))
        		.pollingEvery(Duration.ofSeconds(3))
        		.ignoring(NoSuchElementException.class);

        WebElement element = wait.until(new Function<WebDriver, WebElement>()
        {
        @Override
        public WebElement apply(WebDriver driver)
        {
        WebElement text = driver.findElement(By.xpath(
        "//span[text()='Select a delivery location to see product availability and delivery options']"));
        if (text.isDisplayed())
        {
        return text;
        } else
        {
        return null;
        }
        }
        });
		

	}

}
