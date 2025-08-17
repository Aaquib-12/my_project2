package WebTables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tables2 {
	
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
	
	public void table2()
	{
		String part1="//table/tbody/tr[";
		String part2="]/td[";
		String part3="]";

		
		
		for(int i=1;i<=36;i++)
		{
			
			for(int j=1;j<=8;j++)
			{
				
				System.out.print(driver.findElement(By.xpath(part1+i+part2+j+part3)).getText()+"\t");
				
			}
			System.out.println();
		}
		
		
	}

}
