package Nov20;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandling3 {

WebDriver driver;

private void SwitchTo(String ExpectedTitle) {

	Set<String> WindowIds =driver.getWindowHandles();
	
	Iterator<String> it =WindowIds.iterator();

	  while(it.hasNext())
	  {
		  
		  driver.switchTo().window(it.next());
		  
		  
		  if(driver.getTitle().equals(ExpectedTitle))
		  {
			  break;
		  }
	  }
	
	
}



@BeforeTest

public void setup()
{
	
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://livetech.in/");
	driver.manage().window().maximize();
	
}
	
@Test

public void mulwindow() throws InterruptedException
{
	String HomeWindowId =driver.getWindowHandle();
	
	try
	{
		driver.findElement(By.xpath("//i[@class='fa fa-close']")).click();
	}
	catch(Exception e)

	{
		System.out.println(e.getMessage());
	}

	driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'facebook')]")).click();
	
	SwitchTo("LiveTech | Facebook");
	driver.findElement(By.xpath("//span[text()='Email address or phone number']/following-sibling::input"))
	.sendKeys("Aaquib");
	
	Thread.sleep(10000);
	
driver.switchTo().window(HomeWindowId);
	
	Thread.sleep(2000);
	
	try
	{
		driver.findElement(By.xpath("//i[@class='fa fa-close']")).click();
	}
	catch(Exception e)

	{
		System.out.println(e.getMessage());
	}

	
	driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'instagram')]")).click();

	Thread.sleep(10000);
	
	SwitchTo("LiveTech Testingtools (@livetechqa) | Instagram profile");	
	
	
	Thread.sleep(13000);
	driver.findElement(By.xpath("//h2[text()='livetechqa']")).click();
	 
	 Thread.sleep(4000);
	 
	 driver.switchTo().window(HomeWindowId);
		
		
		
		
	}
	@AfterTest

	public void teardown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}

	
	
	
	
	
	
	
	
}



	

