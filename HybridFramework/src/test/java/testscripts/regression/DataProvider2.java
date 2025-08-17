package testscripts.regression;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest1;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProvider2 extends BaseTest1 {
	
WebDriver driver;

@BeforeMethod

public void setup()
{

	String BrowserName=configProperties.getProperty("browser");	
	
	if(BrowserName.equalsIgnoreCase("chrome"))
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		
	}
	
	else if(BrowserName.equalsIgnoreCase("edge"))
	{
		WebDriverManager.edgedriver().setup();
		driver=new EdgeDriver();
		
	}
	
	else if(BrowserName.equalsIgnoreCase("firefox"))
	{
		WebDriverManager.firefoxdriver().setup();
		driver=new FirefoxDriver();
		
	}
	
	
	driver.get(configProperties.getProperty("url"));
	driver.manage().window().maximize();
	driver.manage().
	timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(configProperties.getProperty("implicitWait"))));
	
	
}
	
@Test(dataProvider="getdata")

public void logintest(String uName, String pwd, String expTitle)
{
	
	driver.findElement(By.name("username")).sendKeys(uName);
	driver.findElement(By.name("password")).sendKeys(pwd);
	driver.findElement(By.xpath("//input[@id='login']")).click();
	
	Assert.assertEquals(driver.getTitle(), expTitle);
	
	
}


@DataProvider

public Object[][] getdata()
{
	
	Object[][] data=new Object[4][3];
	
	
	
	data[0][0]="Aaquib123";
	data[0][1]="Aaquib12@";
	data[0][2]="Adactin.com - Search Hotel";
	
	data[1][0]="Aaquib123";
	data[1][1]="Aaquib125";
	data[1][2]="Adactin.com - Hotel Reservation System";
	
	data[2][0]="Aaquib125";
	data[2][1]="Aaquib12@";
	data[2][2]="Adactin.com - Hotel Reservation System";
	
	data[3][0]="Aaquib122";
	data[3][1]="Aaquib128";
	data[3][2]="Adactin.com - Hotel Reservation System";
	
	return data;
	
	
	
}
	
@AfterMethod

public void teardown() throws InterruptedException
{
	Thread.sleep(3000);
	driver.quit();
}
	
	

}
