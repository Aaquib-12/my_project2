package Nov24;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FrameHandling2 {

WebDriver driver;

@BeforeTest

public void setup()
{
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://www.angelfire.com/super/badwebs/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
}
	
@Test

public void mulframe() throws InterruptedException
{
    driver.switchTo().frame("main");
    driver.findElement(By.xpath("//a[contains(@href,'monkeyspaw')]")).click();
    Thread.sleep(3000);
    driver.switchTo().defaultContent();
    
    driver.switchTo().frame("contents");
    driver.findElement(By.xpath("//font[contains(text(),'Hate Frames Page')]")).click();
    Thread.sleep(3000);
    
    driver.switchTo().defaultContent();
    Thread.sleep(3000);
    
}

@AfterTest

public void teardown() throws InterruptedException
{
	Thread.sleep(2000);
	driver.quit();
}

}
