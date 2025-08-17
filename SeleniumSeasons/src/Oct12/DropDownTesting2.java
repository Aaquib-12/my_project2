package Oct12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownTesting2 {

	public static void main(String[] args) throws InterruptedException {

		// using select class
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		//new Select(driver.findElement(By.id("searchDropdownBox"))).selectByIndex(11);
		//new Select(driver.findElement(By.id("searchDropdownBox"))).selectByValue("search-alias=stripbooks"); 
		new Select(driver.findElement(By.id("searchDropdownBox"))).selectByVisibleText("Books");
		
		Thread.sleep(3000);
		
		driver.quit();
		
		
	}

}
