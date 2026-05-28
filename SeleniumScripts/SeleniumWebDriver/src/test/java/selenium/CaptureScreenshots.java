package selenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshots {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
	
		WebDriver driver=new ChromeDriver();
		driver.get("https://amazon.in");
//driver.get("https://demo.nopcommerce.com");
		driver.manage().window().maximize();  //maximize the driver window
		
		//fullpage screenshot
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		
		File sourceFile1=ts.getScreenshotAs(OutputType.FILE);
		
		File targetFile1=new File("/Users/bincymathew/eclipse-workspace/SeleniumWebDriver/ScreenShots/fullpage1.png");
				
		//File targetFile4=new File(System.getProperty("user.dir")+"/SeleniumWebDriver/ScreenShots/fullpage4.png");
		
		sourceFile1.renameTo(targetFile1);  //copy sourcefile to target file
		
		//WebElement  inside search context
		
		//specific area from the page
		
		//getScreenshotAs  called from webelement
		
		WebElement feature =driver.findElement(By.xpath("//div[@id='desktop-grid-2']"));
		
        File sourceFile2=feature.getScreenshotAs(OutputType.FILE);
		
		File targetFile2=new File("/Users/bincymathew/eclipse-workspace/SeleniumWebDriver/ScreenShots/feature.png");
		
		//sourceFile2.renameTo(targetFile2);
		
		//Another way check
		FileUtils.copyFile(sourceFile2, targetFile2);

		
		//specific webelement
		
        WebElement feature1 =driver.findElement(By.xpath("//a[text()=' Electronics ']"));
		
        File sourceFile3=feature1.getScreenshotAs(OutputType.FILE);
		
		File targetFile3=new File("/Users/bincymathew/eclipse-workspace/SeleniumWebDriver/ScreenShots/feature1.png");
		
		sourceFile3.renameTo(targetFile3);
		
		driver.close();
	}

}
