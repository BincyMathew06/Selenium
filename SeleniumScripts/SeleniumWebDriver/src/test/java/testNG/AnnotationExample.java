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
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class AnnotationExample {
	
	
	@BeforeMethod
	void login() {
		System.out.println("login to application");
	}
	
	@Test(priority=1)
	void search() {
		System.out.println("Search application");
	}
	
	@Test(priority=2)
	void advanceSerach() {
		System.out.println(" advanced search application");
	}
	
	@AfterMethod
	void logout() {
		
		System.out.println("logout from application");
		
	}

}
