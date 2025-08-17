package oct19;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class scrolltoelement1 {

	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://www.amazon.in/");	
	driver.manage().window().maximize();
	}
	
	
	@Test
	public void scrolltoelement() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//span[text()='Best Sellers in Beauty' and@class='a-truncate-full a-offscreen']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();",element);
		Thread.sleep(6000);
	}
	
	@AfterTest
	
	public void teardown() throws InterruptedException
	{
	
		Thread.sleep(2000);
		driver.quit();
	}
	
}
