package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class ShadowDOM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//WebDriverManager.chromedriver().setup();	
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		driver.get("https://www.dev.automationtesting.in/shadow-dom");
		
        driver.manage().window().maximize();
        
        
        WebElement shadowHost = driver.findElement(By.cssSelector("shadow-host-selector"));

     // Get shadow root
     JavascriptExecutor js = (JavascriptExecutor) driver;
     WebElement shadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost);

     // Now locate elements inside the shadow DOM
     WebElement innerElement = shadowRoot.findElement(By.cssSelector("input#username"));
     innerElement.sendKeys("testuser");


	}

}
