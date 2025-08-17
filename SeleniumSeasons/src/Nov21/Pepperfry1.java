package Nov21;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pepperfry1 {
	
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

public void pepperfry()
{
	
	WebElement block=driver.findElement(By.xpath("//p[text()='Partner With Us']/parent::div"));
	List<WebElement> allLinks=block.findElements(By.tagName("a"));
	
	System.out.println("No of Links "+allLinks.size());
	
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
