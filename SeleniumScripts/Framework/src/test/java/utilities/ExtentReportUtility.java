package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBases.BaseClass;



public class ExtentReportUtility implements ITestListener {

	// UI look and feel
		public ExtentSparkReporter sparkReporter;
		
		//common info in the report  tester name 
		public ExtentReports extent;
		
		//updating the test results
		public ExtentTest test;
		
		String repName;
		
	  public  void onStart(ITestContext context) {
		    
			  
			  System.out.println("Test Execution Started");
			  //sparkReporter =new ExtentSparkReporter(System.getProperty("/Users/bincymathew/eclipse-workspace/SeleniumWebDriver/reports/MyReport.html"));
			  
			  SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
			  
			  Date dt=new Date();
			  
			  String CurrentTimeStamp=df.format(dt);
			  
			  String CurrentTimeStamp1= new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
			  
			  repName="Test-Report-"+CurrentTimeStamp+".html";
			  sparkReporter =new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/" +repName);
			  sparkReporter.config().setDocumentTitle("Automation Report");
			  sparkReporter.config().setReportName("Functional Testing");
			  //sparkReporter.config().setTheme(Theme.DARK);
			  
			  sparkReporter.config().setTheme(Theme.STANDARD);
			  
			  
			  extent= new ExtentReports();
			  extent.attachReporter(sparkReporter);
			  
			  extent.setSystemInfo("Computer Name", "localhost");
			  extent.setSystemInfo("Environment", "QA");;
			  extent.setSystemInfo("Tester Name", System.getProperty("user.name"));
			  //extent.setSystemInfo("OS", "mac");
			  //extent.setSystemInfo("Browser name ", "Chrome");
			  
			  String os=context.getCurrentXmlTest().getParameter("os");
			  extent.setSystemInfo("Operating System", os);
			  
			  String browser=context.getCurrentXmlTest().getParameter("browser");
			  extent.setSystemInfo("Browser name ", browser);
			  
			  List<String> includedGroups=context.getCurrentXmlTest().getIncludedGroups();
			  
			  if(!includedGroups.isEmpty()) {
				  
				  extent.setSystemInfo("Groups name ", includedGroups.toString());
			  }
			  
			  
		  }

	  
	  /*public  void onTestStart(ITestResult result) {
		    
			System.out.println("Test Started OnTestStart");
			
			
		  }*/
	  
	  public  void onTestSuccess(ITestResult result) {
		  System.out.println("Test passed OnTestSuccess");
		  test=extent.createTest(result.getTestClass().getName());
		  test.assignCategory(result.getMethod().getGroups());
			test.log(Status.PASS, result.getName()+"got successfully executed");
			
			
			
	  }

	  
	  public  void onTestFailure(ITestResult result) {
		     System.out.println("Test failed OnTestFailure");
		     
		     test=extent.createTest(result.getTestClass().getName());
			  test.assignCategory(result.getMethod().getGroups());
		     
		      test=extent.createTest(result.getName() +"got failed");
			  test.log(Status.FAIL, result.getName() +"got failed");
			  test.log(Status.INFO, result.getThrowable().getMessage());
			  
			  try {
				  
				  String imgPath=new BaseClass().captureScreenShot(result.getName());
				  test.addScreenCaptureFromPath(imgPath);
			  }
			  
			  catch(IOException e) {
				  
				  e.printStackTrace();
				  
			  }
		  }
	  
	  public  void onTestSkipped(ITestResult result) {
		  test=extent.createTest(result.getTestClass().getName());
		  test.assignCategory(result.getMethod().getGroups());
	     
		  test.log(Status.SKIP, "Test case SKIPPED is:" + result.getName());
		  test.log(Status.INFO, "Test case SKIPPED is:" + result.getThrowable().getMessage());
		 
	  }
	  
	  public  void onFinish(ITestContext context) {
		  extent.flush();
		  
		  String PathOfExtentReport=System.getProperty("user.dir")+"/reports/" +repName;
		  
		  File extentReport=new File(PathOfExtentReport);
		  
		  try {
			  
			  Desktop.getDesktop().browse(extentReport.toURI());
			  
		  }
		  catch(IOException e) {
			  
			  e.printStackTrace();
		  }
		  
		  //Add Email
		  
		/*  try {
			  
			  URL url= new URL("file:///"+System.getProperty("user.dir")+"//reports//" +repName);
			  
			  //create email message
			  
			  ImageHtmlEmail email=new ImageHtmlEmail();
			  email.setDataSourceResolver(new DataSourceUrlResolver(url));
			  email.setHostName("smtp.googleemail.com");
			  email.setSmtpPort(465);
			  email.setAuthenticator(new DefaultAuthenticator("mailid","password"));
			  email.setFrom("mailid");
			  email.setSubject("Test Treults");
			  email.setMsg("PFA report");
			  email.addTo("mailid"); //receiver
			  email.attach(url," extent report" ,"please check report");
			  email.send();
		  
		  }
		  
		  catch (Exception e) {
			  
			  e.printStackTrace();
		  }
		  */
		  
	  }
}


