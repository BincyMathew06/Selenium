package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBases.BaseClass;

public class TC003_LoginTest extends BaseClass{
	
	
	 @Test(groups= {"Sanity","Master"})
		public void verify_login() {
		 
		  try{
		    	
		   logger.info("***Starting Login test case***");
		    
		 
			HomePage hp=new HomePage(driver);
			//hp.setUserName("Admin");
			//hp.setPassword("admin123");
			hp.setUserName(prop.getProperty("username"));
			hp.setPassword(prop.getProperty("password"));
			
			hp.clickLogin();
			
			logger.info("***Clicked on login***");
			
			LoginPage lp= new LoginPage(driver);
			
			
			
			
			logger.info("Validation");
			Thread.sleep(3000);
			Assert.assertEquals(driver.getTitle(),"OrangeHRM");
			//Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
			
			if(driver.getCurrentUrl().equals("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index")) {
				
				boolean targetPage=lp.isDashboardMessageExists();
				
				Assert.assertEquals(targetPage, true ,"Login failed");
				
				//Assert.assertTrue(targetPage);
				
				logger.info("Finished tc003");
			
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
