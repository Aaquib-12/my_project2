package WebTables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tables1 {
	
	WebDriver driver;
	
	@BeforeTest
	
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	
	public void table1()
	{
		
		String part1="//table/tbody/tr[";
		String part2="]/td[1]";
		
		for(int i=1;i<=36;i++)
		{
			
			System.out.println(driver.findElement(By.xpath(part1+i+part2)).getText());
		}
		
		
	}

}
