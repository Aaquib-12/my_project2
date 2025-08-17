package Oct7;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownTesting5 {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("Aaquib123");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Aaquib12@");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='login']")).click();
		Thread.sleep(3000);
		
		//WebElement dropdown	=driver.findElement(By.xpath("//select[@class='search_combobox']"));
		//List<WebElement> allitems=dropdown.findElements(By.tagName("option"));
		
		//using select class
		
		List<WebElement> allitems = new Select(driver.findElement(By.xpath("//select[@class='search_combobox']"))).getOptions();
		
		
		
		System.out.println("No of items in dropdown :"+allitems.size());
		
		for(int i=0;i<allitems.size();i++)
		{
			System.out.println(allitems.get(i).getText());
		}
		driver.quit();
	}

}
