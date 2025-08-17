package testscripts.regression;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Pages.LoginPage;
import Pages.SearchHotelPage;
import base.BaseTest;
import utils.UtilKit;

public class ValidateSearchHotelUsingPOM extends BaseTest{

	
@Test(dataProvider="getData")

public void ValidateSearchHotelTest(HashMap<String, String> dataMap) throws InterruptedException
{
	/*
	LoginPage loginPage=new LoginPage();
	
	loginPage.usernametextbox(dataMap.get("username"));
	loginPage.passwordtextbox(dataMap.get("password"));
	loginPage.loginbutton();
	loginPage.validatetitle("Expected Title");
	
	Thread.sleep(3000);
*/
	
	LoginPage loginPage=new LoginPage();
	
	
	loginPage.usernametextbox(dataMap.get("username"));
	loginPage.passwordtextbox(dataMap.get("password"));
	loginPage.loginbutton();
	
	//loginPage.validatetitle("Expected Title");
	
	SearchHotelPage searchHotelPage=new SearchHotelPage();
	
	searchHotelPage.validatetitle(dataMap.get("Expected Title1"));
	
	
	searchHotelPage.locationdropdown(dataMap.get("Location"));
	Thread.sleep(2000);
	searchHotelPage.hoteldropdown(dataMap.get("Hotels"));
	Thread.sleep(2000);
	searchHotelPage.roomtypedropdown(dataMap.get("Room Type"));
	Thread.sleep(2000);
	searchHotelPage.Noofroomsdropdown(dataMap.get("Number of Rooms"));
	Thread.sleep(2000);
	searchHotelPage.checkindatetextbox(dataMap.get("Check In Date"));
	Thread.sleep(2000);
	searchHotelPage.checkoutdatetextbox(dataMap.get("Check Out Date"));
	Thread.sleep(2000);
	searchHotelPage.adultsperroomdropdown(dataMap.get("Adults per Room"));
	Thread.sleep(2000);
	searchHotelPage.childrensperroomdropdown(dataMap.get("Children per Room"));
	Thread.sleep(2000);
	searchHotelPage.searchbutton();
	searchHotelPage.validatetitle(dataMap.get("Expected Title2"));
	
	
	
}

@DataProvider

public Object[][] getData()
{
	
	Object[][] data=new Object[1][1];
	
	data[0][0]=UtilKit.getTestData("TC-102");
	
	
	return data;
	
}
	
	
	
	
	
}
