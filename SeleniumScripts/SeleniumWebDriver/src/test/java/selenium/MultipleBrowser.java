package selenium;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class MultipleBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		//driver.navigate().to("https://demo.nopcommerce.com");
		
		//URL myurl=new URL("https://demo.nopcommerce.com");
		
		
		
		//driver.navigate().to(myurl);
		
		driver.manage().window().maximize();
		
		driver.findElement(By.partialLinkText("OrangeHRM")).click();
		
		Set<String> windowIds=driver.getWindowHandles();
		System.out.println(windowIds);
		
		
		for (String WindId:windowIds) {
			
			String title=driver.switchTo().window(WindId).getTitle();
			
			if(title.equals("OrangeHRM"))
			{
				System.out.println(driver.getCurrentUrl());
				//some validation on parent window
			}
			
			else if(title.equals("Human Resources Management Software | OrangeHRM")){
				
				System.out.println(driver.getCurrentUrl());
			}
			
		}

         driver.close();  //single browser close
	}

}
