package selenium;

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
		//driver.get("https://amazon.in");
		
		// get method to launch application url
		
		driver.get("https://testautomationpractice.blogspot.com");
		
		
		driver.manage().window().maximize();  //maximize the driver window
		WebElement m=driver.findElement(By.xpath("(//input[@id='sunday'])"));
		m.click();
		
		//Select all the check box
		
		//All the checkboxes to variable
		
		
	
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		
		/*		for(WebElement x:m1) {
			
			x.click();
			
		}*/
		
		//Select last 3 check boxes
	
	/*	for(int i=4; i<m1.size();i++) {
			
			m1.get(i).click();
		}*/
		
		//Select first 3 check boxes  //sunday selected
		
			for(int i=0; i<3;i++) {
				
				checkboxes.get(i).click();
			}
//unselect check box
			
			
	    for(int i=0; i<checkboxes.size();i++) {
	    	
	    	if(checkboxes.get(i).isSelected())
				
				checkboxes.get(i).click();
			}
			
	}

}
