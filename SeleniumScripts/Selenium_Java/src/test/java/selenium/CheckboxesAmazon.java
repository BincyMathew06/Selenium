package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

// How do you handle checkboxes
//How do click on even check boxes
//how do you click on middle check box
//Dynamic checkbox in amazon


public class CheckboxesAmazon {
	
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		 driver=new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://amazon.in");
		
		// get method to launch application url
		
		//driver.get("https://testautomationpractice.blogspot.com");
		
		
		driver.manage().window().maximize();  //maximize the driver window
		WebElement m=driver.findElement(By.id("twotabsearchtextbox"));
        m.sendKeys("iphone",Keys.ENTER);
        
        WebElement input=driver.findElement(By.xpath("//a[@aria-label=\"Apply the filter Get It by Tomorrow to narrow results\"]/descendant::i[@class='a-icon a-icon-checkbox']"));
        
        boolean b=input.isSelected();
        
        if(!b) {
        	
        	input.click();
        }
	}

}
