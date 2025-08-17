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
import org.testng.annotations.Test;

import base.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest extends BaseTest {
	
	
WebDriver driver;

@BeforeMethod
public void setup()
{

	String browsername=configProperties.getProperty("browser");
	
	if(browsername.equalsIgnoreCase("chrome"))
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		
	}
	
	else if(browsername.equalsIgnoreCase("edge"))
	{
		WebDriverManager.chromedriver().setup();
		driver=new EdgeDriver();
		
	}
	else if(browsername.equalsIgnoreCase("firefox"))
	{
		WebDriverManager.chromedriver().setup();
		driver=new FirefoxDriver();
		
	}
	
driver.get(configProperties.getProperty("url")); 
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(configProperties.getProperty("implicitWait"))));
	
}
@Test
public void LoginTest1()
{
	
	driver.findElement(By.name("username")).sendKeys("Aaquib123");
	driver.findElement(By.name("password")).sendKeys("Aaquib12@");
	driver.findElement(By.xpath("//input[@id='login']")).click();
	
	Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");
	
}
@Test
public void LoginTest2()
{
	
	driver.findElement(By.name("username")).sendKeys("Aaquib123");
	driver.findElement(By.name("password")).sendKeys("Aaquib125");
	driver.findElement(By.xpath("//input[@id='login']")).click();
	
	Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
	
	
}
@Test
public void LoginTest3()
{
	
	driver.findElement(By.name("username")).sendKeys("Aaquib125");
	driver.findElement(By.name("password")).sendKeys("Aaquib12@");
	driver.findElement(By.xpath("//input[@id='login']")).click();
	
	Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
	
	
}
@Test
public void LoginTest4()
{
	
	driver.findElement(By.name("username")).sendKeys("Aaquib129");
	driver.findElement(By.name("password")).sendKeys("Aaquib126");
	driver.findElement(By.xpath("//input[@id='login']")).click();
	
	Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
	
	
}

	

}
