package testcases;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import junit.framework.Assert;

public class LoginTest {
@Test
void login()
{
	try {
	int num=10/0;
	System.out.println("LOGIN SUCCESSFULL");
	} catch (Exception e) {
		
	}
	
	}

	

@Test
 void logout() {
	boolean input =false;
	SoftAssert soft=new SoftAssert();
	soft.assertTrue(input);
	//Assert.assertTrue(input);
	System.out.println("LOGOUT SUCCESSFUL");
}
}