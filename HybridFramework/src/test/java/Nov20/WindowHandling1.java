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

public class WindowHandling1 {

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

public void windowhandling() throws InterruptedException
{
	
	try
	{
		driver.findElement(By.xpath("//i[@class='fa fa-close']")).click();
		
	}
	catch(Exception e)
	{
		System.out.println(e.getMessage());
	}

	
   String HomeWindowId=driver.getWindowHandle();
	
driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'facebook')]")).click();

    Set<String> WindowIds =driver.getWindowHandles();
    
    
    Iterator<String> it=WindowIds.iterator();
    
    while(it.hasNext())
    {
    	driver.switchTo().frame(it.next());
    	if(driver.getTitle().equals("LiveTech | Facebook"))
    	{
    		break;
    	}
    	
    }
	
    driver.findElement
    (By.xpath("//span[text()='Email address or phone number']/following-sibling::input"))
    .sendKeys("Aaquib");
	
    Thread.sleep(3000);
    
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


    driver.findElement
    (By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'instagram')]")).click();
    
    
   WindowIds =driver.getWindowHandles();
   it=WindowIds.iterator();
    
    while(it.hasNext())
    {
    	driver.switchTo().frame(it.next());
    	if(driver.getTitle().equals("LiveTech Testingtools (@livetechqa) | Instagram profile"))
    	{
    		break;
    	}
    	
    }
    
    driver.findElement(By.xpath("//h2[text()='livetechqa']")).click();
    Thread.sleep(2000);
    
    driver.switchTo().window(HomeWindowId);
    Thread.sleep(2000);
    
}
	@AfterTest
	
	public void teardown()
	{
		driver.quit();
	}
	
	
	
}
