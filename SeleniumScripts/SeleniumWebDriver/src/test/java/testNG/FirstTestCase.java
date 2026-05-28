package testNG;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

/*
 * Open App
 * Login
 * LogOut
 */

public class FirstTestCase {
	
    @Test (priority=50)
	void openapp()
	{
		System.out.println("Opening application");
		
	}
	
	@Test(priority=50)
	void login() {
		System.out.println("login to application");
	}
	
	@Test (priority=-100)
	void logout() {
		
		System.out.println("logout from application");
		
	}
}
