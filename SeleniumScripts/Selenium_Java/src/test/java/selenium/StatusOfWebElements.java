package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StatusOfWebElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
WebDriver driver =new ChromeDriver();
		
		driver.get("http://www.amazon.in");

		WebElement searchStore =driver.findElement(By.xpath("//a[@id='nav-link-accountList']"));
		
		//List<WebElement> searchStore =driver.findElements(By.xpath("//a[@id='nav-link-accountList']"));

		searchStore.isDisplayed();
		
	  	System.out.println("Display Status " + searchStore.isDisplayed());
		
		System.out.println("Enable Status "+searchStore.isEnabled());

		//dropdown ,checkbox ,radiobutton
		
		System.out.println("Enable Status "+searchStore.isSelected());
		
		//to select the radio button 
		searchStore.click();
		System.out.println(searchStore.isSelected());

	}

}
