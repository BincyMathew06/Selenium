package StepDefenitions;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

import pageObjects.LoginPage;

public class BaseClass {
	
	public WebDriver driver;
	public LoginPage lp;
	
	public static Logger logger; 
	
	public Properties prop;
	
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
			 
			Files.copy(sourceFile, targetFile);
			 
			 return targetFilePath;
			 
			 
		 }

	

}
