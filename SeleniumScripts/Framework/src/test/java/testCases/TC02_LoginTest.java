package testCases;

import org.testng.annotations.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBases.BaseClass;



public class TC02_LoginTest extends BaseClass {

	
	
	 @Test(groups= {"Sanity" ,"Master"})
		void verify_login3() {
		 
			HomePage hp=new HomePage(driver);
			hp.setUserName(randomString());
			//hp.setUserName(randomString()+"@gmail.com");
			//hp.setUserName(randomString().toUpperCase()+"@gmail.com");
			hp.setPassword(randomAlphaNumeric());
			hp.clickLogin();
			
			//Assert.assertEquals(driver.getTitle(),"OrangeHRM");
			Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
			logger.info("Finished tc002");
		} 
	
}
