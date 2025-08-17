package Nov21;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleWindow1 {

WebDriver driver;
	
@BeforeTest
public void setup()
{
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://livetech.in/");
	driver.manage().window().maximize();
}

@Test
public void windowhandle() throws InterruptedException
{
	

 String homeWindowId =driver.getWindowHandle();
 try 	  
	
 {
	 driver.findElement(By.xpath(""));
 }
 catch(Exception e)
 {
	 System.out.println(e.getMessage());
 }
 finally
 {
	driver.switchTo().window(homeWindowId);
 }
	  
driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'facebook')]")).click();

//JavascriptExecutor js=(JavascriptExecutor)driver;
//js.executeScript("argument[0].click();"); 
	  
	 
	 Thread.sleep(5000);
	  
	
	Set<String> windowIds =driver.getWindowHandles();
	
	Iterator<String> it=windowIds.iterator();
	
	while(it.hasNext())
	{
		driver.switchTo().window(it.next());
		
		if(driver.getTitle().equals("LiveTech | Facebook"))
		{
			break;
		}
		
	}
	
driver.findElement
(By.xpath("//span[text()='Email address or phone number']/following-sibling::input[contains(@name,'email')]"))
.sendKeys("Aaquib");
driver.switchTo().window(homeWindowId);
Thread.sleep(2000);
}


@AfterTest

public void teardown() throws InterruptedException
{
	Thread.sleep(2000);
	driver.quit();
}
}
