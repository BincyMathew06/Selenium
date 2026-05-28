package testNG;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.AssertJUnit;


/*
 * Open App
 * Login
 * Search
 * Adva
 * LogOut
 */

public class DependencyMethods {
	
	 @Test (priority=1)
		void openapp()
		{
		 AssertJUnit.assertTrue(false);
			
		}
		
		@Test(priority=2 , dependsOnMethods= {"openapp"})
		void login() {
			Assert.assertTrue(true);
		}
		
		@Test(priority=3 , dependsOnMethods= {"login"})
		void Search() {
			Assert.assertTrue(true);
		}
		
		@Test(priority=4 , dependsOnMethods= {"login" ,"Search"})
		void advancesSearch() {
			Assert.assertTrue(true);
		}
		
		@Test (priority=-5, dependsOnMethods= {"login"})
		void logout() {
			
			Assert.assertTrue(true);
			
		}

}
