package Oct8;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AdactinApp {
	
	
	@BeforeTest
	
	public void setUp()
	{
		System.out.println("Start Browser");
		System.out.println("Launch App");
	}
	
	@AfterMethod
	
	public void teardown()
	{
		System.out.println("Browser Closed");
	}
	

	@Test(priority=1)
	
	public void logintest()
	{
	
	String s1="Live Tech";
	String s2="Live Tech";
		
	Assert.assertTrue(s1.equals(s2));	
	System.out.println("Login Successful");	
		
	}
	
	@Test(priority=0)
	
	public void registrationtest()
	{
		System.out.println("Registration Successful");
	}
	
	@Test(priority=2)
	
	public void forgotpassword()
	{
		System.out.println("Forgot Password Successful");
	}
	
	@Test(priority=3,dependsOnMethods="logintest")
	
	public void changepassword()
	{
		System.out.println("Password Change Successful");
	}
	
	
	
}
