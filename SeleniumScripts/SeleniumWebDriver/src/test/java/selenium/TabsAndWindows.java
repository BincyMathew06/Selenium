package selenium;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;



public class TabsAndWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		System.out.println("ho");
		
		// open in new Tab
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://google.com");
		
		System.out.println("hi");
		
		
		driver.manage().window().maximize();
		
		//open in new browser window
		
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		driver.get("https://amazon.com");

	}

}
