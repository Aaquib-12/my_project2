package oct19;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HighlightDemo2 {

	
	WebDriver driver;
	
	@BeforeTest
	
	public void setup()
	{
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
		 
	}
	
	@Test
	public void highlight() throws InterruptedException
	{
		
		
		findElementBy("//input[@id='username']").sendKeys("Aaquib123");
		Thread.sleep(2000);
		findElementBy("//input[@id='password']").sendKeys("Aaquib12@");
		Thread.sleep(2000);
		findElementBy("//input[@id='login']").click();
		
/*		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("Aaquib123");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Aaquib12@");
		driver.findElement(By.xpath("//input[@id='login']")).click();
		
	*/	
		Assert.assertEquals(driver.getTitle(),"Adactin.com - Search Hotel");
		
		
	}

	private WebElement findElementBy(String xpath) {
		
		WebElement element =null;
		element =driver.findElement(By.xpath(xpath));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0]. setAttribute('style', 'border:2px solid red; background:yellow')", element);
		
		return element;
		
	}
	
	@AfterTest
	
	public void teardown() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
		
	}
	
	
	

}
