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

public class AlertHandle2 {

WebDriver driver;

@BeforeTest

public void setup()
{
	
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/v4/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
}

@Test

public void alerthandle() throws InterruptedException
{
	
	driver.findElement(By.xpath("//input[@name='uid']")).sendKeys("mngr266311");
	driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Admin123$");
	driver.findElement(By.xpath("//input[@name='btnLogin']")).click();
	
	Thread.sleep(5000);
	
	driver.findElement(By.xpath("//a[text()='Delete Customer']")).click();
	Thread.sleep(5000);
	driver.findElement(By.xpath("//input[@name='cusid']")).sendKeys("1234");
	Thread.sleep(5000);
	driver.findElement(By.xpath("//input[@name='AccSubmit']")).click();
	Thread.sleep(5000);
	  Alert al=driver.switchTo().alert();
	
	  Assert.assertEquals(al.getText(), "Do you really want to delete this Customer?");
	  
	  al.accept();
	  
	  Alert al1=driver.switchTo().alert();
	  Assert.assertEquals(al1.getText(), "Customer does not exist!!");
	  Thread.sleep(5000);
	  al1.accept();
	
}
	
	
@AfterTest

public void teardown() throws InterruptedException
{
	Thread.sleep(3000);
	driver.quit();
}


}
