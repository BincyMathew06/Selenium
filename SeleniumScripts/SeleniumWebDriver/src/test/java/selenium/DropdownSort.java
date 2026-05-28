package selenium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
        driver.manage().window().maximize();
		List<String> originalList =new ArrayList<String>();
		List<String> tempList =new ArrayList<String>();
		
		//driver.get("https://testautomationpractice.blogspot.com");
		
		//driver.manage().window().maximize();  //maximize the driver window
		
		//WebElement dropdwn=driver.findElement(By.xpath("//select[@id='country']"));
		
		  WebElement dropdwn=driver.findElement(By.id("dropdown-class-example"));
		
		Select sobj=new Select(dropdwn);
		
		List<WebElement> options=sobj.getOptions();
		
		for(WebElement k:options) {
			
			if(!(k.getText().equals("Select"))){
			
			originalList.add(k.getText());
			tempList.add(k.getText());
			}
			
		}
		
		System.out.println("List before sorting"+tempList);
		
		
		Collections.sort(tempList);
		
		System.out.println("List after sorting"+tempList);
		
		if(originalList.equals(tempList)) {
			
			System.out.println("Sorted");
		}
		
		else {
			
			System.out.println("not Sorted");
		}

	}

}
