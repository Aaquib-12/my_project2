package Nov21;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleWindow {
	
	WebDriver driver;
	
	@BeforeTest
	
	public void setup()
	{
	
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("http://livetech.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void multiplewindow() throws InterruptedException
	{
/*		try
		{
			
		
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@title='chat widget' and @class='open']")));
			driver.findElement(By.xpath("//a[@id='btnClose']")).click();
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		finally
		{
			driver.switchTo().defaultContent();
		}
	
*/
     //    JavascriptExecutor js=(JavascriptExecutor) driver;
	//	js.executeScript("window.scrollBy(0,0);");

		
		String homeWindowId=driver.getWindowHandle();
		
		driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'facebook')]")).click();
		
		
		Set<String> WindowIds= driver.getWindowHandles();
		
		Iterator<String> it = WindowIds.iterator();
		
		while(it.hasNext())
		{
			
			driver.switchTo().window(it.next());
			
			if(driver.getTitle().equals("LiveTech | Facebook"))
			{
				break;
			}
			
			}
		
	driver.findElement(By.xpath
	("//span[text()='Email address or phone number']/following-sibling::input[contains(@name,'email')]")).sendKeys("Aaquib");

	Thread.sleep(2000);
	
	driver.switchTo().window(homeWindowId);
	Thread.sleep(2000);
	
	}
	
@AfterTest

public void teardown()
{
	driver.quit();
}
}
