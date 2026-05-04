package testcases;


import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class MobileTest {
	@BeforeSuite
	void  beforeSuite() {
		System.out.println("Before suite");
	}
	@AfterSuite
	void afterSuite() {
		System.out.println("After suite");
		
	}
	
	@Test
	void MobileLogin()
	{
		System.out.println("MOBILE LOGIN SUCCESSFUL");
	}
	@Test
	
	void MobileLogout() {
		System.out.println("MOBILE LOGOUT SUCCESSFUL");
	}

}
