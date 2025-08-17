package Oct4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MethodsinWebElement1_2 {

	public static void main(String[] args) throws InterruptedException {
		
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.get("https://adactinhotelapp.com/");
    driver.manage().window().maximize();
    
    Thread.sleep(3000);
	driver.findElement(By.id("username")).sendKeys("Aaquib12");
	Thread.sleep(3000);
    driver.findElement(By.id("password")).sendKeys("Aaquib12@");
    Thread.sleep(3000);
    driver.findElement(By.id("username")).clear();
    Thread.sleep(3000);
    driver.findElement(By.id("login")).click();
    Thread.sleep(3000);
    System.out.println(driver.findElement(By.id("username_span")).getText()); 
    Thread.sleep(3000);
    System.out.println(driver.findElement(By.id("username_span")).getAttribute("class"));
    Thread.sleep(3000);
    System.out.println(driver.findElement(By.id("username_span")).getAttribute("src"));
    Thread.sleep(3000);
    System.out.println(driver.findElement(By.id("username_span")).getCssValue("color"));
    driver.quit();
    
    
    
	}

}
