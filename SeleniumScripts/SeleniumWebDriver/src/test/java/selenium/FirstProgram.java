package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

import junit.framework.Assert;

/*
 * Launch Browser
 * Open Url
 * Validate Title
 * Close Browser
 */
public class FirstProgram {

	public static void main(String[] args) {
	
	//Launching the Browser
		

		
	WebDriver driver=new ChromeDriver();
	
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
