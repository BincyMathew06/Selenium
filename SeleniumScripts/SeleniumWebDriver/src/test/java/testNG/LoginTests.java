package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.*;

public class LoginTests {
	
@Test(priority=1 , groups= {"Sanity"})
	
	void loginByEmail() {
	
	System.out.println("login by email");
		
	}

@Test(priority=2,groups= {"Sanity"})
	
	void loginByFacebook() {
	System.out.println("login by facebook");
		
	}


@Test(priority=3, groups= {"Sanity"})

void loginByTwitter() {
	System.out.println("login by twitter");
	
}

}
