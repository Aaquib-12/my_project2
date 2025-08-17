package testscripts.regression;

import org.testng.annotations.Test;

import Keywords.ApplicationKeyword;
import base.BaseTest;

public class ValidateLoginUsingKeywordDriven extends BaseTest{
	
	
	
	@Test
	
	public void ValidateloginTest()
	{
		
		ApplicationKeyword app=new ApplicationKeyword();
		
		app.openBrowser();
		app.launchapp();
		app.type("username_textbox", "Aaquib123");
		app.type("password_textbox", "Aaquib12@");
		app.click("login_button");
		app.validatetitle("Adactin.com - Search Hotel");
		app.close();
		
		}

}
