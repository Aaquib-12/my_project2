package oct20;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTable3 {
	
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

public void webtable()
{
	
	WebElement table=driver.findElement(By.xpath("//table[@class='zebra fw tb-theme']/tbody"));
	
	List<WebElement> rows=table.findElements(By.tagName("tr"));
	
	for(WebElement row:rows)
	{
		
		List<WebElement> cols=row.findElements(By.tagName("td"));
		
		for(WebElement col:cols)
		{
			System.out.print(col.getText()+"\t");
		}
		System.out.println();
	}
		
	
}
@AfterTest

public void teardown() throws InterruptedException
{
    Thread.sleep(2000);
	driver.quit();
}
}
