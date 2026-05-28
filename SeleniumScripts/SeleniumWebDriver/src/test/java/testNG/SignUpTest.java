package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class SignUpTest {
	
@Test(priority=1,groups= {"Regression"})
	
	void signupByEmail() {
	
	System.out.println("signup by email");
		
	}

@Test(priority=2,groups= {"Regression"})
	
	void signupByFacebook() {
	System.out.println("signup by facebook");
		
	}


@Test(priority=2,groups= {"Regression"})

void signupByTwitter() {
	System.out.println("signup by twitter");
	
}


}
