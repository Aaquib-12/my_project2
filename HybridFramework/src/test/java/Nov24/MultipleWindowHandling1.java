package Nov24;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleWindowHandling1 {



	
	
	
	
	
	
WebDriver driver;


private void SwitchTo(String ExpectedTitle) {
	
	Set<String> windowids =driver.getWindowHandles();
	
	Iterator<String> it =windowids.iterator();
	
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
	
	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	
}

@Test

public void mulwin() throws InterruptedException
{
	
	
	String HomeWindowId=driver.getWindowHandle();
	
	try
	{
		driver.findElement(By.xpath("//i[@class='fa fa-close']")).click();
	}
	catch(Exception e)
	{
		System.out.println(e.getMessage());
	}
	
	
	driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'facebook')]")).click();
	   
	SwitchTo("LiveTech | Facebook") ;
	
	driver.findElement(By.xpath
			("//span[text()='Email address or phone number']/following-sibling::input")).sendKeys("Aaquib");
				 
			Thread.sleep(3000);

			driver.switchTo().window(HomeWindowId);
			
			try
			{
				 driver.findElement(By.xpath("//i[@class='fa fa-close']")).click();   
			}

			catch(Exception e)
			{
				   System.out.println(e.getMessage());
			}

	driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'instagram')]")).click();
	
	SwitchTo("LiveTech Testingtools (@livetechqa) | Instagram profile") ;
	
	
	driver.findElement(By.xpath("//h2[text()='livetechqa']")).click();

	Thread.sleep(10000);


	driver.switchTo().window(HomeWindowId);
	
	
}

@AfterTest

public void teardown() throws InterruptedException
{
	Thread.sleep(30000);
	driver.quit();
}
	
	
	
	
	
}
