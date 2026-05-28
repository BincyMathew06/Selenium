package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class DropdownSelect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		WebDriver driver=new ChromeDriver();
		//driver.get("https://amazon.in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		// get method to launch application url
		
		driver.get("https://testautomationpractice.blogspot.com");
	
		driver.manage().window().maximize();  //maximize the driver window
		
		WebElement ddCountryEle=driver.findElement(By.xpath("//select[@id='country']"));
		
		//Select class object (elemt passed)
		
		Select ddCountry=new Select(ddCountryEle);
		
		//Select option from dropdown
		
		//Select by visible text
		
		ddCountry.selectByVisibleText("France");
		
		//value is an attribute 
		ddCountry.selectByValue("japan");
		
		ddCountry.selectByIndex(3); //germany
		
		//Captuture the options from the dropdown
		
		List<WebElement>options = ddCountry.getOptions(); // return list of webelement
		System.out.println(options.size());
		
		//Printing the options
		
		for (int i=0;i<options.size();i++)
		{
			System.out.println(options.get(i).getText());
			
		}
		
		for(WebElement i :options) {
			System.out.println(i.getText());
		}
		
//Bootstrap dropdowns  div or button tags (multi select)
		
		
	}

}
