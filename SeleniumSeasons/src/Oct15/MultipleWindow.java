package Oct15;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleWindow {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver =new ChromeDriver();
		driver.get("https://livetech.in/");
		driver.manage().window().maximize();
		
		
		
		String HomeWindowId = driver.getWindowHandle();
		
		 driver.findElement(By.xpath("//ul[@class='topsocial']/descendant::a[contains(@href,'facebook')]")).click();
		
		 JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();" ,driver.getClass());
			
		 
		 
	//	JavascriptExecutor js=(JavascriptExecutor) driver;
	//	js.executeScript("window.scrollBy(0,0);");
		 
       
		
		Set<String> windowIds= driver.getWindowHandles();
		
		Iterator<String> it = windowIds.iterator();
		
		while(it.hasNext())
		{
			
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("LiveTech | Facebook"))
			{
				break;
			}
			
		}
		
		driver.findElement(By.xpath("//span[text()='Email address or phone number']/following-sibling::input[contains(@name,'email')]")).sendKeys("Aaquib");
		Thread.sleep(3000);
		
		driver.switchTo().window(HomeWindowId);
		
	//	 JavascriptExecutor js=(JavascriptExecutor) driver;
			
		//	js.executeScript("arguments[0].click();" ,driver.getClass());
				
		
		Thread.sleep(3000);
		
		
		driver.quit();
		
		
		
	}

}
