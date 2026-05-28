package selenium;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
        driver.manage().window().maximize();
        
        WebElement dropdwn=driver.findElement(By.id("dropdown-class-example"));
        
        // Creating selevt class object
        // select class constructor accept webelemnt as parameter
        Select s=new Select(dropdwn);
        
        s.selectByVisibleText("Option1");
        s.selectByValue("option2");
        s.selectByIndex(3);
       
        //getOptions method
        
        List<WebElement> allOptions=s.getOptions();
        
        for(WebElement option :allOptions) {
        	
        	System.out.println(option.getText());
        	
        	if(option.getText().equals("Option2")) {
        		
        		option.click();
        		
        		break;
        	}
        }
	}

}
