package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class AnnotationClass4 {
	
	

	@Test
	void advanceSerach() {
		System.out.println(" advanced search application from class3");
	}
	
	@AfterSuite
	void as() {
		
		System.out.println("after suite");
		
	}
	@BeforeSuite
	void bs() {
		
		System.out.println("before suite");
		
	}

}
