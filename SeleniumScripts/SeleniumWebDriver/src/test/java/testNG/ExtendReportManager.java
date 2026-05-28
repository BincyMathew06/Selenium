package testNG;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtendReportManager implements ITestListener {
	
	// UI look and feel
	public ExtentSparkReporter sparkReporter;
	
	//common info in the report  tester name 
	public ExtentReports extent;
	
	//updating the test results
	public ExtentTest test;
	
	
  public  void onStart(ITestContext context) {
	    
		  
		  System.out.println("Test Execution Started");
		  //sparkReporter =new ExtentSparkReporter(System.getProperty("/Users/bincymathew/eclipse-workspace/SeleniumWebDriver/reports/MyReport.html"));
		  
		  sparkReporter =new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/MyReport.html");
		  sparkReporter.config().setDocumentTitle("Automation Report");
		  sparkReporter.config().setReportName("Functional Testing");
		  //sparkReporter.config().setTheme(Theme.DARK);
		  
		  sparkReporter.config().setTheme(Theme.STANDARD);
		  
		  
		  extent= new ExtentReports();
		  extent.attachReporter(sparkReporter);
		  
		  extent.setSystemInfo("Computer Name", "localhost");
		  extent.setSystemInfo("Environment", "QA");;
		  extent.setSystemInfo("Tester Name", "Bincy");;
		  extent.setSystemInfo("OS", "mac");;
		  extent.setSystemInfo("Browser name ", "Chrome");;
		  
	  }

  
  /*public  void onTestStart(ITestResult result) {
	    
		System.out.println("Test Started OnTestStart");
		
		
	  }*/
  
  public  void onTestSuccess(ITestResult result) {
	  System.out.println("Test passed OnTestSuccess");
	  
	  test=extent.createTest(result.getName());
		test.log(Status.PASS, "Test case PASSED is:" + result.getName());
		
		
  }

  
  public  void onTestFailure(ITestResult result) {
	     System.out.println("Test failed OnTestFailure");
	     
	      test=extent.createTest(result.getName());
		  test.log(Status.FAIL, "Test case FAILED is:" + result.getName());
		  test.log(Status.FAIL, "Test case FAILED is:" + result.getThrowable());
	  }
  
  public  void onTestSkipped(ITestResult result) {
	  test=extent.createTest(result.getName());
	  test.log(Status.SKIP, "Test case SKIPPED is:" + result.getName());
	 
  }
  
  public  void onFinish(ITestContext context) {
	  extent.flush();
  }
	
	

}
