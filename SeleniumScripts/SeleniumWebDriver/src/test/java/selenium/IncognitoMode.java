package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;



public class IncognitoMode {

	public static void main(String[] args) {
		
		
        ChromeOptions options=new ChromeOptions();
		
		options.addArguments("--incognito");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://opensource-demo.orangehrmlive.com/");
		System.out.println(driver.getTitle());
		
		driver.quit();
		
		/* EdgeOptions options =new EdgeOptions();
		 * options.setPageLoadStrategy(PageLoadStrategy.EAGER)
		 * WebDriver driver=new EdgeDriver(options);
		 */

	}

}
