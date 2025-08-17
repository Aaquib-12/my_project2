package Oct8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseHover1 {
	public static void main(String[] args) throws InterruptedException {
	
		
		WebDriverManager.chromedriver().setup();
	 	WebDriver driver = new ChromeDriver();
	 	driver.get("https://www.icicibank.com/");
		driver.manage().window().maximize();
	    
		Thread.sleep(3000);
		
	        Actions action =new Actions(driver);
	        action.moveToElement(driver.findElement(By.xpath("//span[text()='Loans']")))
	        .pause(3000)
	        .moveToElement(driver.findElement(By.xpath("//label[text()='Agri and Rural Finance']")))
	        .pause(3000)
	        .click(driver.findElement(By.xpath("//a[text()='Tractor Loan ']")))
	        .pause(3000)
	        .build()
	        .perform();
	        
	        driver.quit();
	        }
	
	
	
	
}
