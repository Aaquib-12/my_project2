package testscripts.regression;

import java.util.HashMap;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Pages.LoginPage;
import Pages.SearchHotelPage;
import base.BaseTest;
import utils.UtilKit;

public class ValidateLoginUsingPOM extends BaseTest{
	
@Test(dataProvider="getData")	
	
public void ValidateLoginTest(HashMap<String, String> dataMap)
{
	LoginPage loginPage =PageFactory.initElements(driver, LoginPage.class);
	
	
	loginPage.usernametextbox(dataMap.get("username")); 
	loginPage.passwordtextbox(dataMap.get("password"));
	loginPage.loginbutton();
	
	SearchHotelPage searchHotelPage=PageFactory.initElements(driver, SearchHotelPage.class);
	
	searchHotelPage.validatetitle(dataMap.get("Expected Title"));
	
	
   	
}

@DataProvider


public Object[][] getData()
{
	
	Object[][] data=new Object[1][1];	
	
	data[0][0]=UtilKit.getTestData("TC-100");
	
	return data;
	
}



}
