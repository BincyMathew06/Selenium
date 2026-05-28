package testCases;

import org.testng.annotations.Test;
import org.testng.Assert;
import pageObjects.HomePage;
import testBases.BaseClass;

public class TC01_LoginTest extends BaseClass {

	
	 @Test(groups= {"Regression" ,"Master"})
		public void verify_login2() {
		 
		  try{
		    	
		   logger.info("***Starting Login test case***");
		    
		 
			HomePage hp=new HomePage(driver);
			//hp.setUserName("Admin");
			//hp.setPassword("admin123");
			hp.setUserName(prop.getProperty("username"));
			hp.setPassword(prop.getProperty("password"));
			
			hp.clickLogin();
			
			logger.info("***Clicked on login***");
			
			
			logger.info("Validation");
			Thread.sleep(3000);
			Assert.assertEquals(driver.getTitle(),"OrangeHRM");
			//Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
			
			if(driver.getCurrentUrl().equals("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index")) {
				
				Assert.assertTrue(true);
				logger.info("Finished tc001");
			}
			
			else
			{
				logger.error("Test failed");
		    	logger.debug("debug log");
				Assert.assertTrue(false);
			}
		    }
		    catch(Exception e){
		    	
		    	logger.error("Test failed");
		    	logger.debug("debug log");
		    	Assert.fail();
		    }
		    
		}


}
