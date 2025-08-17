package testscripts.regression;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Pages.LoginPage;
import Pages.RegistrationPage;
import base.BaseTest;
import utils.UtilKit;

public class ValidateRegistrationUsingPOM extends BaseTest{
	
	@Test(dataProvider="getData")
	
	public void ValidateRegistrationTest(HashMap<String, String> dataMap) throws InterruptedException
	{
		
		LoginPage loginPage=new LoginPage();
		
		loginPage.registrationlink();
		Thread.sleep(3000);
	
		RegistrationPage registrationPage=new RegistrationPage();
	
		registrationPage.validatetitle(dataMap.get("Expected Title"));
		registrationPage.usernametextbox(dataMap.get("Username"));
		registrationPage.passwordtextbox(dataMap.get("Password"));
		registrationPage.confirmpasswordtextbox(dataMap.get("Confirm Password"));
		registrationPage.Fullnametextbox(dataMap.get("Full Name"));
		registrationPage.EmailAdresstextbox(dataMap.get("Email Address"));
		registrationPage.CaptchaTextbox(dataMap.get("Captcha Text"));
		registrationPage.TermsAndConditionCheckbox();
		
	//	Assert.assertTrue(false);
		
	}
	
	@DataProvider
	public Object[][] getData()
	{
		
		
		
		Object[][] data=new Object[1][1];
		
		
		data[0][0]= UtilKit.getTestData("TC-101");
	
		
		
		return data;
		
	}

	

}
