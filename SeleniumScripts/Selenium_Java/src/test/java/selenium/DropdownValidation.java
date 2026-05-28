package selenium;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;



public class DropdownValidation {

	public static void main(String[] args) {
		
	
		WebDriver driver=new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
        driver.manage().window().maximize();
		ArrayList<String> ExpectedOption =new ArrayList<String>();
		
		ExpectedOption.add("Option1");
		
		ExpectedOption.add("Option2");
		
		ExpectedOption.add("Option3");
		
		WebElement dropdwn=driver.findElement(By.id("dropdown-class-example"));
		
		Select sobj=new Select(dropdwn);
		
		List<WebElement> options=sobj.getOptions();
		
		for(int i=1;i<options.size();i++) {
			
			String data1=options.get(i).getText();
			//because of Select
			String data2=ExpectedOption.get(i-1);
			
			Assert.assertEquals(data1, data2);
					
			}
		
		driver.close();

		}
		

	}


