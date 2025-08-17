package testscripts.regression;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Keywords.ApplicationKeyword;
import base.BaseTest;
import utils.UtilKit;

public class ValidateLoginUsingHybrid extends BaseTest	 {
	
	
	
	@Test(dataProvider="getData")
	
	public void ValidateLoginTest(HashMap<String, String> dataMap) throws InterruptedException
	{
		ApplicationKeyword app=new ApplicationKeyword();
		
		app.openBrowser();
		app.launchapp();
		app.type("username_textbox", dataMap.get("username"));
		app.type("password_textbox", dataMap.get("password"));
		app.click("login_button");
		
		app.validatetitle(dataMap.get("Expected Title"));
		
		app.close();
		
	}
	
	@DataProvider
	
	public Object[][] getData()
	{
		
		Object[][] data=new Object[1][1];
		
		data[0][0]=UtilKit.getTestData("TC-100");
		
		
		return data;
		
	}
	

}
