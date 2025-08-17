package Keywords;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import base.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class GenericKeyword extends BaseTest {
	
	
	
	public void openBrowser()
	{
		String browsername=configProperties.getProperty("browser");	
		
		if(browsername.equalsIgnoreCase("chrome"))
		{
		    WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		}
		else if(browsername.equalsIgnoreCase("edge"))
		{
		    WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		else if(browsername.equalsIgnoreCase("firefox"))
		{
		    WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
		}
		
		}
	
	public void launchapp()
	{
		driver.get(configProperties.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().
		implicitlyWait(Duration.ofSeconds(Long.parseLong(configProperties.getProperty("implicitWait"))));
		
	}

	public WebElement getelement(String locatorkey)
	{
	    WebElement element=null;	
		
	    element=driver.findElement(getlocator(locatorkey));
		return element;
		
	}
	
	public By getlocator(String locatorkey)
	{
		By by=null;
		
		if(locatorkey.endsWith("_id"))
		{
			
			by=By.id(locatorProperties.getProperty(locatorkey));
		}
		else if(locatorkey.endsWith("_name"))
		{
			
			by=By.name(locatorProperties.getProperty(locatorkey));
		}
		
		else if(locatorkey.endsWith("_linktext"))
		{
			
			by=By.linkText(locatorProperties.getProperty(locatorkey));
		}
		
		else if(locatorkey.endsWith("_xpath"))
		{
			
			by=By.xpath(locatorProperties.getProperty(locatorkey));
		}
		
		else 
		{
			
			by=By.xpath(locatorProperties.getProperty(locatorkey));
		}
		
		return by;
		
		
	}
	
	public void click(String locatorkey)
	{
		getelement(locatorkey).click();
	}
	public void clear(String locatorkey)
	{
		getelement(locatorkey).clear();
	}
	
	public void type(String locatorkey, String text)
	{
		getelement(locatorkey).sendKeys(text);
	}
	
	public void selectoptionfromdropdown(String locatorkey, String option)
	{
		new Select(getelement(locatorkey)).selectByVisibleText(option);
	}
	
	public void close()
	{
		driver.quit();
	}
}
