package Nov24;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertHandle {
	
WebDriver driver;

@BeforeTest

public void setup()
{
	
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	
}

@Test

public void alerthandle() throws InterruptedException
{
	
	driver.findElement(By.xpath("//input[@class='signinbtn']")).click();
	Thread.sleep(3000);
	
	Alert al=driver.switchTo().alert();
	
	Assert.assertEquals(al.getText(), "Please enter a valid user name");
	
	al.accept();
	
	
	
}

	
@AfterTest

public void teardown() throws InterruptedException
{
	Thread.sleep(3000);
	driver.quit();
}



}
