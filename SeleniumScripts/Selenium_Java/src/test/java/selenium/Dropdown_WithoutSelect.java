package selenium;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//with out select

public class Dropdown_WithoutSelect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//with out using select class
		
		WebDriver driver=new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
        driver.manage().window().maximize();
        
        WebElement dropdwn=driver.findElement(By.id("dropdown-class-example"));
        
        List<WebElement> options=driver.findElements(By.tagName("option"));
        
        
        for(WebElement option:options) {
        	
        	if(option.getText().equals("Option2")) {
        		
        		option.click();
        		
        		break;
        	}
        }
        

	}

}
