package selenium;



import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown_GetOptions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
        driver.manage().window().maximize();
        
        WebElement dropdwn=driver.findElement(By.id("dropdown-class-example"));
        
        // Creating selevt class object
        // select class constructor accept webelemnt as parameter
        Select s=new Select(dropdwn);
        
        //getOptions method
        
        List<WebElement> allOptions=s.getOptions();
        
        ArrayList originalList=new ArrayList();
        ArrayList tempList=new ArrayList();
        
        
        for(WebElement option :allOptions) {
        	
        	originalList.add(option.getText());
        	tempList.add(option.getText());
        	
        }
        
        
     System.out.println("List before sorting original list"+originalList);
		
     System.out.println("List before sorting temp list"+tempList);
        
        
        Collections.sort(tempList);
        
        System.out.println("List after sorting temp list"+tempList);
        
    if(originalList.equals(tempList)) {
			
			System.out.println("Sorted");
		}
		
		else {
			
			System.out.println("not Sorted");
		}
	}

}
