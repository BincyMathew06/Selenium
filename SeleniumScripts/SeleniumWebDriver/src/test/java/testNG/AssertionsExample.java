package testNG;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;
public class AssertionsExample {
	
	//test method start with test keyword
	@Test
	void testTitle() {
		
		String expectedTitle="OpenCart";
		
		String ActualTitle="OpenShot";

		
		if(expectedTitle.equals(ActualTitle)) 

		{ 
            System.out.println("Test passed");
			Assert.assertTrue(true);

		} 

		else { 

			 
			System.out.println("Test failed");
			Assert.assertTrue(false);

		} 
	}

}
