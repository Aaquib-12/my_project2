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

import base.BaseTest1;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest1 extends BaseTest1 {
	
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
		WebDriverManager.edgedriver().setup();
		driver=new EdgeDriver();
	}
	else if(browsername.equalsIgnoreCase("firefox"))
	{
		WebDriverManager.firefoxdriver().setup();
		driver=new FirefoxDriver();
	}
	
driver.get(configProperties.getProperty("url"));
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait
(Duration.ofSeconds(Long.parseLong((configProperties.getProperty("implicitWait")))));


}

@Test
public void logintest1()
{
	driver.findElement(By.name("username")).sendKeys("Aaquib123");
	driver.findElement(By.name("password")).sendKeys("Aaquib12@");
	driver.findElement(By.xpath("//input[@id='login']")).click();
	
	Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");
	
	
}

@Test
public void logintest2()
{
	driver.findElement(By.name("username")).sendKeys("Aaquib123");
	driver.findElement(By.name("password")).sendKeys("Aaquib126");
	driver.findElement(By.xpath("//input[@id='login']")).click();
	
	Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
	
	
}

@Test
public void logintest3()
{
	driver.findElement(By.name("username")).sendKeys("Aaquib128");
	driver.findElement(By.name("password")).sendKeys("Aaquib12@");
	driver.findElement(By.xpath("//input[@id='login']")).click();
	
	Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
	
	
}

@Test
public void logintest4()
{
	driver.findElement(By.name("username")).sendKeys("Aaquib129");
	driver.findElement(By.name("password")).sendKeys("Aaquib126");
	driver.findElement(By.xpath("//input[@id='login']")).click();
	
	Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
	
	
}
	

@AfterMethod

public void teardown() throws InterruptedException
{
	
	Thread.sleep(3000);
	driver.quit();
}


}