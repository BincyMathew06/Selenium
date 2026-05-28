package testBases;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {
	
public	static WebDriver driver;

public Logger logger; //log4j

public Properties prop;
	
	 @BeforeClass(groups= {"Sanity","master","Regression","datadriven"})
	 @Parameters({"os", "browser"})
	
	 //@Parameters({"browser"})
		public void setup(String os, String br) throws InterruptedException, IOException
		{   
		    //loading config.properties file
		 
		  prop=new Properties();
		  
		  FileReader file=new FileReader("/Users/bincymathew/eclipse-workspace/Framework/src/test/resources/config.properties");
		  
		 // either way works
		 // FileInputStream file1=new FileInputStream("/Users/bincymathew/eclipse-workspace/Framework/src/test/resources/config.properties");
		  prop.load(file);
		 
		 logger=LogManager.getLogger(this.getClass());
		 
		 //Selenium grid set up
		 
		 if(prop.getProperty("execution_env").equals("remote")) {
			 
			 
			 DesiredCapabilities cap=new DesiredCapabilities();
			 
			 //cap.setPlatform(Platform.MAC);
			 
			//cap.setBrowserName("chrome");
			 
			 //os
			 
			 if(os.equalsIgnoreCase("MAC")) {
				 
				 cap.setPlatform(Platform.MAC);
				 
			 }
			 
			 else {
				 
				 System.out.println("No matching");
				 return;
			 }
			 
			 
			 switch(br.toLowerCase()) {
			    
			    case "chrome":cap.setBrowserName("chrome"); break;
			     
			    case "safari":cap.setBrowserName("Safari"); break;
			    
			    default : System.out.println("Invalid Browser name");
			    return;
			    
			    }
			 
			 driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),cap);
	
		 }
		 
		 //No Selenium Grid
		 
		 else {
		    
		    switch(br.toLowerCase()) {
		    
		    case "chrome":driver=new ChromeDriver(); break;
		     
		    case "safari":driver=new SafariDriver(); break;
		    
		    default : System.out.println("Invalid Browser name");
		    return;
		    
		    }

			//driver=new ChromeDriver();
			//driver.manage().deleteAllCookies();
			Thread.sleep(3000);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			//driver.get("https://opensource-demo.orangehrmlive.com/");
			
			//reading url from properties file
			
			driver.get(prop.getProperty("appURL"));
			driver.manage().window().maximize();
			Thread.sleep(3000);
		
			
		}
		}
	 @AfterClass(groups= {"Sanity","master","Regression","datadriven"})
		public void teardown() {
			
			driver.quit();
			
		}
	 
	 public String randomString() {
		 
			String generatedString= RandomStringUtils.randomAlphabetic(5);
			return generatedString;
		 }
		  
	 public String randomNumber() {   
		String generatedNumber= RandomStringUtils.randomNumeric(10); 
		return generatedNumber; 
			 }
		 
		 public String randomAlphaNumeric() {
			String generatedString= RandomStringUtils.randomAlphabetic(5);
			String generatedNumber= RandomStringUtils.randomNumeric(10);	 
			return (generatedString+"@"+generatedNumber); 
				 
		}
		 
		 public String  captureScreenShot(String tName) throws IOException{
			 
			 String CurrentTimeStamp= new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
			 
			 TakesScreenshot ts= (TakesScreenshot) driver;
			 File sourceFile=ts.getScreenshotAs(OutputType.FILE);
			 
			 String targetFilePath=System.getProperty("user.dir")+"/screenshots/" +tName+ "_" +CurrentTimeStamp+".png";
			 
			 File targetFile= new File(targetFilePath);
			 
			FileUtils.copyFile(sourceFile, targetFile);
			 
			 return targetFilePath;
			 
			 
		 }


}
