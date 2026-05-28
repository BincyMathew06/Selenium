package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBases.BaseClass;
import utilities.DataProviders;

/*
 * Data is valid  login success  test pass logout
 * Data is valid login failed test failed
 * 
 * 
 * Data is Invalid  login success  test fail logout
 * Data is Invalid login failed test pass
 * 
 *
 */

public class TC004_LoginDataDrivenTest extends BaseClass {

	
	 @Test(dataProvider= "LoginData", dataProviderClass=DataProviders.class , groups="datadriven") // getting dataprovider from different package
		public void verify_login1(String username, String password, String result) {
		 
		
		 
		  try{
			  
			
		    	
		   logger.info("***Starting Login TC004 DDT test case***");
		    
		 
			HomePage hp=new HomePage(driver);
			hp.setUserName(username);
			hp.setPassword(password);
			
			hp.clickLogin();
			
			logger.info("***Clicked on login***");
			
			logger.info("Validation");
			
			
			LoginPage lp= new LoginPage(driver);
			
			boolean targetPage=lp.isDashboardMessageExists();
			
			
			/*
			 * Data is valid  login success  test pass logout
			 * Data is valid login failed test failed
			 * 
			 * 
			 * Data is Invalid  login success  test fail logout
			 * Data is Invalid login failed test pass
			 * 
			 *
			 */
			
			
			if (result.equalsIgnoreCase("valid")) {
				
				if(targetPage==true)
				{
					
					
					lp.clickLogOut();
				Assert.assertTrue(true);
				}
				
				else {
					
					Assert.assertTrue(false);
				}
			}
			
			else {
				
				if(targetPage==true)
				{
					
					lp.clickLogOut();
					Assert.assertTrue(false);
					
				}
				
				else {
					
					Assert.assertTrue(true);
				}
				
				
				
			}
		
		 }
		    catch(Exception e){
		    	
		    	logger.error("Test failed");
		    	logger.debug("debug log");
		    	Assert.fail();
		    }
		    
		  
		  logger.info("***Starting Login TC004 DDT test case***");
		}
	
}
