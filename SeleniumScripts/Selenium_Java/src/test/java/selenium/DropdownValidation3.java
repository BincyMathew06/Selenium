package selenium;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

//with out select

public class DropdownValidation3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
        driver.manage().window().maximize();
        
        WebElement dropdown=driver.findElement(By.id("dropdown-class-example"));
        
        // Create an object of Select class

        Select s=new Select(dropdown);
        
        //getOptions()  method 
        
        List<WebElement> options=s.getOptions();
        
        for(int i=0;i<options.size();i++) {
      
        	if(i==1) {
        		
        		
        		options.get(i).click();
        		
        	}
        }
        
        
        // to select even options
        
        for(int i=0;i<options.size();i++) {
            
        	if(i%2==0) {
        		
        		
        		options.get(i).click();
        		
        	}
        }
        

	}

}
