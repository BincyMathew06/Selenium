package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import org.testng.annotations.AfterTest;


public class AnnotationClass3 {
	


	@Test(priority=2)
	void advanceSerach() {
		System.out.println(" advanced search application");
	}
	
	@AfterTest
	void logout() {
		
		System.out.println("logout from application after test");
		
	}


}
