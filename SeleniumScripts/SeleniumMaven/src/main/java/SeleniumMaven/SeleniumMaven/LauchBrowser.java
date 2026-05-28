package SeleniumMaven.SeleniumMaven;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LauchBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		
		//WebDriverManager.firefoxdriver().setup();
		//WebDriverManager.edgedriver().setup();
		
		driver.get("http://www.amazon.in");
		
		//driver.navigate().to("http://www.amazon.in");
        String a= "//a[@id='nav-link-accountList']";
        
        System.out.println("Title is"+driver.getTitle());
        
        System.out.println("Current url is"+driver.getCurrentUrl());
        
        System.out.println("Pagesource is "+driver.getPageSource());
		
        
				

	}

}
