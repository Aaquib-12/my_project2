package Nov20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FrameHandling1 {
	
	
WebDriver driver;

@BeforeTest
public void setup()
{
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://jqueryui.com/droppable/");
	driver.manage().window().maximize();
	
}

@Test

public void multipleframe()
{

	 //  driver.switchTo().frame(0);
	//driver.switchTo().frame("demo-frame");
	driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
	
    
        Actions action=new Actions(driver);
	    action.dragAndDrop(driver.findElement(By.xpath("//div[@id='draggable']")), 
	    driver.findElement(By.xpath("//div[@id='droppable']")))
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
