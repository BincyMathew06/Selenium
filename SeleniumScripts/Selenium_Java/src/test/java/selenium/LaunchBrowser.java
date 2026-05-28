package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
         WebDriver driver=new ChromeDriver();
		
		//WebDriverManager.firefoxdriver().setup();
		//WebDriverManager.edgedriver().setup();
		
		driver.get("http://www.amazon.in");
		
		driver.manage().window().maximize();
		
		driver.navigate().to("http://www.amazon.in");
 
        
        System.out.println("Title is "+driver.getTitle());
        
        System.out.println("Current url is "+driver.getCurrentUrl());
        
        System.out.println("Pagesource is "+driver.getPageSource());
		
        driver.close();
        

	}

}
