package selenium;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;



public class EnableExtentions {
	
	//CRX file for the extentions to chrome browser
	//CRX extractor downloader
	//download CRX for addblocker extension (right click on the extention) to location
	//pass the crx file location
	
	//ublock origin
	
	

	public static void main(String[] args) {

		
        ChromeOptions options=new ChromeOptions();
        
        File file=new File ("/Users/bincymathew/eclipse-workspace/SeleniumWebDriver/AddBlocker.crx");
		
		options.addExtensions(file);
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://opensource-demo.orangehrmlive.com/");
		System.out.println(driver.getTitle());
		
		driver.quit();

	}

}
