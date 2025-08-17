package Oct12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownTesting1 {

	public static void main(String[] args) throws InterruptedException {

	// using conventional way
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
		driver.findElement(By.id("searchDropdownBox")).sendKeys("books");
		
		Thread.sleep(3000);
		driver.quit();
		
	}

}
