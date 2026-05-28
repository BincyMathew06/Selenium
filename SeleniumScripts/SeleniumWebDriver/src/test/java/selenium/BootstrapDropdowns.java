package selenium;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class BootstrapDropdowns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
		//driver.get("https://amazon.in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		// get method to launch application url
		
		driver.get("https://jquery-az.com/boots/demo.php?ex=63.0_2");
	
		driver.manage().window().maximize();  //maximize the driver window
		
		driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click(); //open dropdown options
		
		
		//Select single option from dropdown
		
		driver.findElement(By.xpath("//input[@value='jQuery']")).click();
		
		//capture all the option and then find out the size
		
		//ul[@class='multiselect-container dropdown-menu']//label
		
List<WebElement> options1=	driver.findElements(By.xpath("//ul[@class='multiselect-container dropdown-menu']//label"));
		System.out.println("Number of options"+options1.size());
		
		for (WebElement i : options1) {
			
			System.out.println(i.getText());
			
		}
	//Select multiple options
		
		
for (WebElement j : options1) {
			
			if(j.getText().equals("Java")||j.getText().equals("Python")) {
				j.click();
			}
			
		}
	}

}
