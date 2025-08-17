package oct28;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AppLaunch1 {
	
	
	RemoteWebDriver driver;
	
	@BeforeTest
	
	public void setUp() throws IOException
	{
		FileInputStream fis  = new FileInputStream("properties/config.properties");
		Properties pr= new Properties();
		pr.load(fis);
		String BrowserName= pr.getProperty("browser");
		
		if(BrowserName.equals("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		}
		else if(BrowserName.equals("edge"))
		{
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		else if(BrowserName.equals("firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
		}
		
		driver.get(pr.getProperty("url"));
		driver.manage().window().maximize();
		
	}
       @Test
       public void launch()
       {
    	   
       }
	
       @AfterMethod
       public void teardown() throws InterruptedException
       {
    	   Thread.sleep(3000);
    	   driver.quit();
       }
       
	
}
