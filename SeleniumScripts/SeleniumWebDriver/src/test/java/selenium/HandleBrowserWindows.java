package selenium;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) throws MalformedURLException {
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
		
		List<String> windowList=new ArrayList(windowIds);
		
		String ParentId=windowList.get(0);
		
		String childId=windowList.get(1);
		
		System.out.println(driver.getTitle());
		
		//Switch to child window
		
		driver.switchTo().window(childId);
		
		System.out.println(driver.getTitle());
		
		//Switch to parent window
		
		driver.switchTo().window(ParentId);
				
		System.out.println(driver.getTitle());

	}

}
