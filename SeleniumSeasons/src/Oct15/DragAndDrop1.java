package Oct15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDrop1 {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriverManager.chromedriver().setup();
		WebDriver driver =new ChromeDriver();
		driver.get("https://emicalculator.net/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		Actions action = new Actions(driver);
	/*	action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loanamountslider']")), 40, 0)
		.pause(5000);
		action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loaninterestslider']")),80, 0)
		.pause(5000);
		
		action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loantermslider']")), -50, 0)
		.pause(3000)
		.build()
		.perform();
		*/
		
/*		action.dragAndDropBy(driver.findElement(By.xpath("//div[@style='width: 25%;']")), 80, 0)
		.pause(5000);
		action.dragAndDropBy(driver.findElement(By.xpath("//div[@style='width: 26.6667%;']")), 150, 0)
		.pause(5000);
		action.dragAndDropBy(driver.findElement(By.xpath("//div[@style='width: 66.6667%;']")), -110, 0)
		.pause(3000)
		.build()
		.perform();
		Thread.sleep(3000);
		
		driver.quit();
	*/
		
		
		
action.dragAndDropBy(driver.findElement(By.xpath("//span[@style='left: 25%;' and @class='ui-slider-handle ui-corner-all ui-state-default']")), 80, 0)
.pause(5000);
action.dragAndDropBy(driver.findElement(By.xpath("//span[@style='left: 26.6667%;' and @class='ui-slider-handle ui-corner-all ui-state-default']")), 155, 0)
.pause(5000);
action.dragAndDropBy(driver.findElement(By.xpath("//span[@style='left: 66.6667%;' and @class='ui-slider-handle ui-corner-all ui-state-default']")), -110, 0)
.pause(3000)
.build()
.perform();
Thread.sleep(3000);
driver.quit();
		
		
		
	}

}
