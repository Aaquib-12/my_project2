package oct20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RadioButton {
	
	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms10.htm");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void radiobutton() throws InterruptedException
	{
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Water']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Beer']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Wine']")).isSelected());
		
		driver.findElement(By.xpath("//input[@value='Beer']")).click();
		Thread.sleep(3000);
		
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Beer']")).isSelected());
		
		
		
		
	}
	
	@AfterTest
	
	public void teardown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}

}
