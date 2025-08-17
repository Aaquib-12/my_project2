package Nov20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class draganddrop1 {
	
WebDriver driver;
	
@BeforeTest

public void setup()
{
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://emicalculator.net/");
	driver.manage().window().maximize();
	
}
	
@Test

public void draganddrop() throws InterruptedException
{
	
	Actions action=new Actions(driver);

action.dragAndDropBy(driver.findElement
(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default' and  @style='left: 25%;']")), 80, 0);

Thread.sleep(3000);
action.dragAndDropBy(driver.findElement
(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default' and  @style='left: 26.6667%;']")), 150, 0);

Thread.sleep(3000);
action.dragAndDropBy(driver.findElement
(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default' and  @style='left: 66.6667%;']")), -110, 0)



.build()
.perform();


	
}

@AfterTest

public void teardown() throws InterruptedException
{
	
	Thread.sleep(3000);
	driver.quit();
}

}
