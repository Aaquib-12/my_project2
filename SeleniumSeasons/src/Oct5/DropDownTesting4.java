package Oct5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownTesting4 {

	public static void main(String[] args) throws InterruptedException {
		
	/*	WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Create new account")).click();
		Thread.sleep(3000);
		
		new Select(driver.findElement(By.id("day"))).selectByValue("28");
		Thread.sleep(3000);
		new Select(driver.findElement(By.id("month"))).selectByValue("7");
		Thread.sleep(3000);
		new Select(driver.findElement(By.id("year"))).selectByValue("1997");
		Thread.sleep(3000);
		
		driver.quit();  */
		
		
		
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
		driver.findElement(By.linkText("Create new account")).click();
		Thread.sleep(3000);
		new Select(driver.findElement(By.id("day"))).selectByVisibleText("30");
		new Select(driver.findElement(By.id("month"))).selectByVisibleText("Jun");
		new Select(driver.findElement(By.id("year"))).selectByVisibleText("1997");
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
