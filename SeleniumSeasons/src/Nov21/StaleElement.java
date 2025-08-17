package Nov21;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StaleElement {
	
	WebDriver driver;
	
	@BeforeTest
	
	public void setup()
	{
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	
	public void staleelement() throws InterruptedException
	{
		WebElement block=driver.findElement(By.xpath("//p[text()='Partner With Us']/parent::div"));
		List<WebElement> allLinks =block.findElements(By.tagName("a"));
		
		

		try
		{
		
			driver.findElement(By.xpath("//iframe[@title='Sign in with Google Button']"));
			driver.findElement(By.xpath("//a[@class='close']")).click();
			
		}
		catch(Exception e)
		{
		   System.out.println(e.getMessage());
		}
		
		finally
		{
			driver.switchTo().defaultContent();
		}
	
		
		
		System.out.println("No of Links "+allLinks.size());

		
	    JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", allLinks.get(0));
		
		
		
		for(int i=0;i<allLinks.size();i++)
		{
		
			System.out.println(allLinks.get(i).getText());
		}
		
	}
@AfterTest

public void teardown() throws InterruptedException
{
	Thread.sleep(2000);
	driver.quit();
	
}
}
