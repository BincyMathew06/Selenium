package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class PaymentTests {
	
@Test(priority=1,groups= {"Sanity" ,"Regression","Functional"})
	
	void PaymentByRupees() {
	
	System.out.println("Payment By Rupees");
		
	}

@Test(priority=2,groups= {"Sanity" ,"Regression","Functional"})
	
	void PaymentByCad() {
	System.out.println("Payment By Cad");
		
	}


@Test(priority=2,groups= {"Sanity","Regression","Functional"})

void PaymentBydollar() {
	System.out.println("Payment By Cad");
	
}


}
