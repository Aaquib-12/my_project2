package Oct15;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleWindowHnadling4 {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://livetech.in/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		try
		{
			driver.findElement(By.xpath("//i[@class='fa fa-close']"));
		}
		catch(Exception e)
		{

			System.out.println(e.getMessage());		
			
		}
		finally
		{
			driver.switchTo().defaultContent();
		}
		
		
		String HomeWindowId = driver.getWindowHandle();
		driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'facebook')]")).click();
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", driver.getClass());
		
		
		Set<String> WindowIds=driver.getWindowHandles();
		
		Iterator<String> it = WindowIds.iterator();
		
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			
			
			if(driver.getTitle().equals("LiveTech | Facebook"));
			{
				break;
			}
			
		}
		
		
		driver.findElement(By.xpath("//span[text()='Email address or phone number']/following-sibling::input")).sendKeys("Aaquib");
		
		Thread.sleep(3000);
		driver.switchTo().window(HomeWindowId);
		
		Thread.sleep(3000);
		
		driver.quit();
	}

}
