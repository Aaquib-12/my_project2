package Oct6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



import io.github.bonigarcia.wdm.WebDriverManager;

public class LinkTesting2 {

	public static void main(String[] args) throws InterruptedException {
//to get link from whole page

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		List<WebElement> allLinks=driver.findElements(By.tagName("a"));
		System.out.println("No. of Links "+allLinks.size());
		
		
		for(int i=0;i<allLinks.size();i++)
		{
			System.out.println(allLinks.get(i).getText());
		}
		driver.quit();
	}

}
