package Oct7;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownTesting4 {

	public static void main(String[] args) throws InterruptedException {

		//using Select class method getOptions():List<WebElement>
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		List<WebElement> alldropdown=new Select(driver.findElement(By.xpath("//select[@id='searchDropdownBox']"))).getOptions();
		
		System.out.println("No of items in dropdown :"+alldropdown.size());
		
		for(int i=0;i<alldropdown.size();i++)
		{
			System.out.println(alldropdown.get(i).getText());
			
		}
		
		
		driver.quit();
	}

}
