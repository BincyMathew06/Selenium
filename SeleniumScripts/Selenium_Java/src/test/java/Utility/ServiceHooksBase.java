package Utility;


import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Collections;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.Scenario;


import org.openqa.selenium.Capabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.logging.LogEntries;

/**
 * This class contains a function to take a screenshot. If more common
 * functionality is needed in your cucumber hooks, you can add the functions
 * here and others will be able to use those functions.
 */
public class ServiceHooksBase {
	
	final Logger logger = LogManager.getLogger(ServiceHooksBase.class);
	final String agentScreenshotDirectory = System.getProperty("user.dir") + File.separator + 
			"target" + File.separator + "screenshots";
	
	/**
	 * This function will take a screenshot and place the jpg file in the "target\screenshots"
	 * directory of your project.
	 * @param driver The WebDriver instance (not WebDriverUIImpl.)
	 * @param fileName This should include the .jpg file extension.
	 */
	public void takeScreenshot(WebDriver driver, String fileName) {
		if((driver != null) && (fileName != null)) {	
			try {
				logger.debug("Taking screenshot...");
				TakesScreenshot scrShot = ((TakesScreenshot) driver);
				File SrcFile = scrShot.getScreenshotAs(OutputType.FILE);
				StringBuilder screenShotFile = new StringBuilder(
					System.getProperty("user.dir") + File.separator + "target" +
					File.separator + "screenshots" + File.separator + fileName);
				File DestFile = new File(screenShotFile.toString());
				FileUtils.copyFile(SrcFile, DestFile);
				logger.info("Saved screenshot to " + screenShotFile.toString());
				ExtentReports extent = new ExtentReports();
				ExtentTest test = extent.createTest("Test");
				test.addScreenCaptureFromPath(screenShotFile.toString());			
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	/**
	 * Overload for takeScreenshot(). This method was one of culprits behind the complaint 
	 * that screenshots were being overwritten. The other culprit was a WebDriverUIImpl method
	 * called takeScreenShot() that used the same file default file name; notice the method name
	 * in WebDriverUIImpl is slightly different.
	 */
	public void takeScreenshot(WebDriver driver) {		
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
		Long millisecondTime = timestamp.getTime();
		StringBuilder fileName = new StringBuilder("fail" + millisecondTime + ".jpg");
		this.takeScreenshot(driver, fileName.toString());
	}
	
	/**
	 * Delete screenshots from the screenshot folder.
	 */
	
	public void deleteScreenshots() {
		File screenshotDir = new File(agentScreenshotDirectory);
		
		if(screenshotDir.exists()) {
			File[] screenshotList = screenshotDir.listFiles();
			
			for(int fileCount = 0; fileCount < screenshotList.length; ++fileCount) {
				screenshotList[fileCount].delete();
			}
		}		
	}
	
	/**
	 * Set up screenshot directory "target\screenshots".
	 */
	
	public void createScreenshotFolder() {
		File screenshotDir = new File(agentScreenshotDirectory);
		
		if(screenshotDir.exists()) {
			logger.debug("Screenshot directory already exists at " + agentScreenshotDirectory);
		}
		
		else {
			boolean dirWasCreated = screenshotDir.mkdirs();
			
			if(dirWasCreated) {
				logger.debug("Screenshot directory created at " + agentScreenshotDirectory);
			}
			
			else {
				logger.error("ERROR Screenshot directory was not created.");
			}			
		}
		
		this.deleteScreenshots();
	}
	
	public void extentReportScreenshot(Scenario scenario) {
		extentReportScreenshot(scenario, null);
	}
	
	public void extentReportScreenshot(Scenario scenario, Integer expectedScreenshotCount) {
		File screenshotDir = new File(agentScreenshotDirectory);
		File[] screenshotList = screenshotDir.listFiles();
		int currentScreenshot;
		int fileCount = screenshotList.length;
		logger.debug("filecount: " + fileCount);
		if(expectedScreenshotCount==null) expectedScreenshotCount=fileCount;
		logger.debug("limiting to : " + expectedScreenshotCount + " number of screenshots");	
		if(fileCount > 0 && fileCount <= expectedScreenshotCount) {
			scenario.log("The following " + expectedScreenshotCount + " screenshots were captured during the test:");
			
			for(currentScreenshot = 0; currentScreenshot < fileCount; ++currentScreenshot) {
				try {
					byte[] screenShotFile = FileUtils.readFileToByteArray(screenshotList[currentScreenshot]);
					scenario.attach(screenShotFile, "image/jpg", screenshotList[currentScreenshot].getName());				
				}
				
				catch(IOException e) {
					e.printStackTrace();
				}
			}
			
		}
		
	}

	@SuppressWarnings("unused")
	public LogEntries getChromeLoggingData(WebDriver driver, String logType) {	
		LogEntries logs = null;
		Capabilities cap = ((RemoteWebDriver) driver).getCapabilities();
	    String browserName = cap.getBrowserName().toLowerCase();		

	    // if browser is not chrome, throw an error and return null log
	    if(driver==null) {
	    	logger.debug("getBrowserLogData: driver is null");
	    	return logs;	
	    }
	    else if(!browserName.equals("chrome")) { 
	    	logger.debug("getBrowserLogData: Skipping chrome browser logging: (Chrome Browser not detected)");
	    	return logs;
	    }
	    else {
		    try {
		    	logger.debug("getBrowserLogData: Getting chrome browser logging: (Chrome Browser detected)");
				logs = driver.manage().logs().get(logType); 		    		    
			}
			catch(Exception ex) {
				logger.error("getChromeLoggingData: Error with chrome logging:" 
						+ ex.getMessage());
			}
	    }
	   
	    
		return logs;
	} 

}
