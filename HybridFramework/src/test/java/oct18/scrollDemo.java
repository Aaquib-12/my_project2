package oct18;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class scrollDemo {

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
	public void launch() throws InterruptedException
	{
		JavascriptExecutor 	js=(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,6000);");
		Thread.sleep(3000);
		
	}
	
	@AfterTest
	
	public void teardown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}
	
}
