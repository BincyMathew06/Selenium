package testNG;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;

public class ListenerExample1 extends TestListenerAdapter {
	
	
	/**
	   * Invoked before running all the test methods belonging to the classes inside the &lt;test&gt; tag
	   * and calling all their Configuration methods.
	   *
	   * @param context The test context
	   */
	  public  void onStart(ITestContext context) {
	    
		  
		  System.out.println("Test Execution Started");
	  }

	 
	
	 /**
	   * Invoked each time before a test will be invoked. The <code>ITestResult</code> is only partially
	   * filled with the references to class, method, start millis and status.
	   *
	   * @param result the partially filled <code>ITestResult</code>
	   * @see ITestResult#STARTED
	   */
	public  void onTestStart(ITestResult result) {
	    
		System.out.println("Test Started OnTestStart");
		
	  }


	
	/**
	   * Invoked each time a test succeeds.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#SUCCESS
	   */
	  public  void onTestSuccess(ITestResult result) {
		  System.out.println("Test passed OnTestSuccess");
	  }

	  /**
	   * Invoked each time a test fails.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#FAILURE
	   */
	  public  void onTestFailure(ITestResult result) {
	     System.out.println("Test failed OnTestFailure");
	  }

	  /**
	   * Invoked each time a test is skipped.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#SKIP
	   */
	  public  void onTestSkipped(ITestResult result) {
		  System.out.println("Test skipped OnTestSkipped");
	  }

	  /**
	   * Invoked after all the test methods belonging to the classes inside the &lt;test&gt; tag have run
	   * and all their Configuration methods have been called.
	   *
	   * @param context The test context
	   */
	  public  void onFinish(ITestContext context) {
		  System.out.println("Test Execution Completed");
	  }
}
