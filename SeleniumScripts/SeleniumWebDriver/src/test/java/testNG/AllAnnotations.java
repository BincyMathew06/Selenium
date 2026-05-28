package testNG;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.*;


public class AllAnnotations {
	
	@Test
	void advanceSerach() {
		System.out.println(" advanced search application from All Annotation");
	}
	
	@Test
	void Serach() {
		System.out.println("  search application from All Annotation");
	}
	
	@AfterSuite
	void as() {
		
		System.out.println("after suite");
		
	}
	@BeforeSuite
	void bs() {
		
		System.out.println("before suite");
		
	}
	
	@AfterTest
	void at() {
		
		System.out.println("after test");
		
	}
	@BeforeTest
	void bt() {
		
		System.out.println("before test");
		
	}
	

	@AfterMethod
	void am() {
		
		System.out.println("after method");
		
	}
	@BeforeMethod
	void bm() {
		
		System.out.println("before method");
		
	}
	
	@AfterClass
	void ac() {
		
		System.out.println("after class");
		
	}
	@BeforeClass
	void bc() {
		
		System.out.println("before class");
		
	}
		
}
