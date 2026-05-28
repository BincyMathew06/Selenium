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


public class Checkboxes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//driver.get("https://amazon.in");
		
		// get method to launch application url
		
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		
		driver.manage().window().maximize();  //maximize the driver window
		
		//Click on specific check box
		WebElement m=driver.findElement(By.xpath("//input[@id='checkBoxOption1']"));
		m.click();
		
		
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[contains(@id,'checkBoxOption')]"));
		
		System.out.println(checkboxes.size());
	
		for(int i=0;i<checkboxes.size();i++) {
			
			checkboxes.get(i).click();
			
		}
	

		
	for(WebElement chbox:checkboxes) {
			
	chbox.click();
			
		}
		
	}

}
