package testNG;

import org.testng.annotations.Test;
import org.testng.Assert;

import org.testng.asserts.SoftAssert;

public class SoftAssertionsExample {

	
//	@Test
	
	
	void testHardAssertions()
	{
		
		Assert.assertEquals(123,"Bincy");
		
		System.out.println("Begin");
		System.out.println("Testing");
	}
	
@Test
	
	void testsoftAssertions()
	{
	SoftAssert sa=new SoftAssert();
	
	// message displays when it is failing
	sa.assertEquals(1, 2, "Test Failed");
	
	
	System.out.println("Begin");
	System.out.println("Testing");
	
	sa.assertAll(); //mandatory
		
	}
}
