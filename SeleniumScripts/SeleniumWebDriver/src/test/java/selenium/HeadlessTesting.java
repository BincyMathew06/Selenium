package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import junit.framework.Assert;

public class HeadlessTesting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions options=new ChromeOptions();
		
		options.addArguments("--headless=new");
		
		// add value true and try
		
		//Launching the Browser
		

			
		WebDriver driver=new ChromeDriver(options);
		
		//WebDriver driver=new SafariDriver();
		
		//ChromeDriver driver1=new ChromeDriver();
		
		//driver.get("http://demo.opencart.com/");
		driver.get("https://opensource-demo.orangehrmlive.com/");
		System.out.println(driver.getTitle());
		
		String actTitle=driver.getTitle();
		
	    if (actTitle.equals("OrangeHRM")) {
	    	System.out.println("Test Passed");
	    }
	    else
	    	
	    {
	    	System.out.println("Test failed");
	    	
	    }
	    
	    //Hard Assertions
	    Assert.assertEquals(actTitle, "OrangeHRM");
	    

	    
	    

	    //close browser
	    
	   // driver.close();
	    driver.quit();

	}

}
