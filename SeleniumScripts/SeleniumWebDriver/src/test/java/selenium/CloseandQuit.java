package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



//Browser method
//testautomation.blogspot.com

public class CloseandQuit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
		//driver.get("https://amazon.in");
		
		// get method to launch application url
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.manage().window().maximize();  //maximize the driver window
		

		
		driver.findElement(By.partialLinkText("OrangeHRM")).click();
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	//driver.close();  // close single browser window where ever the driver is focused
		
		driver.quit(); //close  all browser windows
	}

}
