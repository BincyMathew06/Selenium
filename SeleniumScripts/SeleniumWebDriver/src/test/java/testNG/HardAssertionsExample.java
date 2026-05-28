package testNG;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;
public class HardAssertionsExample {
	
	@Test
	void test() {
		
		//Assert.assertEquals("xyz","xyz1"); //failed
		
		//Assert.assertEquals(123,345); //failed

		
		//Assert.assertEquals(123,"Bincy");  //failed
		
		//Assert.assertEquals(123,"123");  //failed
		
		//Assert.assertNotEquals(1,2);  //passed
		
		//Assert.assertNotEquals(1,1);  //failed
		
		//Assert.assertTrue(true);  //pass
		
		//Assert.assertTrue(false);  //fail
		
		//Assert.assertTrue(1==2);  //failed
		
		//Assert.assertTrue(1==1);  //pass
		
		//Assert.assertFalse(1==2);  //pass
		
		//Assert.assertFalse(1==1);  //fail
		
		AssertJUnit.fail();  //just to fail the test method
		
	}

}
