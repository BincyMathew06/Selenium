package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;



public class AutoSuggestDropdown {
	
	//ElementNotInteractableException
	//org.openqa.selenium.StaleElementReferenceException

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			
		WebDriver driver=new ChromeDriver();
		//driver.get("https://amazon.in");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		// get method to launch application url
		
		
		WebDriverWait mywait=new  WebDriverWait(driver,Duration.ofSeconds(2));
		
		driver.get("https://google.com");

		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("Selenium");
		
		
		List<WebElement> options =driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		
		//List<WebElement> options =driver.findElements(By.xpath("//li[@class='sa_sg']//span"));
		
		System.out.println(options.size());
		
		for (WebElement list: options) {
			
			if(list.getText().contentEquals("selenium")){
				
				list.click();
				break;
				
			}
			
			
		}
		
		
		

	}

}
