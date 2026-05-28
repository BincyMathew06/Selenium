package SeleniumMaven.SeleniumMaven;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

/*
 * Launch Browser
 * Open Url
 * Validate Title
 * Close Browser
 */

public class Program1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Launching the Browser
		WebDriverManager.chromedriver().setup();
		
		
		WebDriver driver=new ChromeDriver();

	}

}
