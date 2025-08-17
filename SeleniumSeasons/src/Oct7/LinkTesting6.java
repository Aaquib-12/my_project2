package Oct7;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LinkTesting6 {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriverManager.chromedriver().setup();
	    ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
	//	WebElement block = driver.findElement(By.xpath("//p[text()='Partner With Us']/parent::div"));
		WebElement block = driver.findElement(By.xpath("//p[text()='Shop Built Safe Products']/parent::div"));
		List<WebElement>allLinks = block.findElements(By.tagName("a"));
		System.out.println("No of Links in Module :"+allLinks.size());
		
		for(int i=0;i<allLinks.size();i++)
		{
			WebElement link= allLinks.get(i);
			System.out.println(link.getText());
			System.out.println(link.getAttribute("href"));
			link.click();
			Thread.sleep(3000);
			
		  System.out.println(driver.getTitle());
		  System.out.println(driver.getCurrentUrl());  
		  driver.navigate().back();
		  Thread.sleep(3000);
		  
		//  block = driver.findElement(By.xpath("//p[text()='Partner With Us']/parent::div"));
		  block = driver.findElement(By.xpath("//p[text()='Shop Built Safe Products']/parent::div"));
		  allLinks = block.findElements(By.tagName("a"));
			
		}
		driver.quit();
	}

}
