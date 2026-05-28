package testNG;

import org.testng.annotations.Test;


import org.testng.annotations.BeforeTest;


public class AnnotationClass2 {
	
	@BeforeTest
	void login() {
		System.out.println("login to application before test");
	}
	
	@Test(priority=1)
	void search() {
		System.out.println("Search application");
	}	

}
