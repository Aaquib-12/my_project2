package Oct6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



import io.github.bonigarcia.wdm.WebDriverManager;

public class LinkTesting4 {

	public static void main(String[] args) throws InterruptedException {
      //assignment

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		
		WebElement block=driver.findElement(By.xpath("//p[text()='Partner With Us']/parent::div"));
		
		List<WebElement> allLinks=block.findElements(By.tagName("a"));
		
		System.out.println("No of Links :"+allLinks.size());
		
		for(int i=0; i<allLinks.size();i++)
		{
			
			System.out.println(allLinks.get(i).getText());
		}
		
		driver.quit();
	}

}
