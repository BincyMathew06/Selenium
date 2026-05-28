package SeleniumMaven.SeleniumMaven;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StatusofWebElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver =new ChromeDriver();
		
		driver.get("http://www.amazon.in");
		
		String a= "//a[@id='nav-link-accountList']";
		
		WebElement searchStore =driver.findElement(By.xpath("//a[@id='nav-link-accountList']"));
		
		//List<WebElement> searchStore =driver.findElements(By.xpath("//a[@id='nav-link-accountList']"));

		searchStore.isDisplayed();
		
	  	System.out.println("Display Status" + searchStore.isDisplayed());
		
		System.out.println("Enable Status"+searchStore.isEnabled());

		//dropdown ,checkbox ,radiobutton
		
		System.out.println("Enable Status"+searchStore.isSelected());
		
		//to select the radio button 
		searchStore.click();
		System.out.println(searchStore.isSelected());
		
		

	}

}
