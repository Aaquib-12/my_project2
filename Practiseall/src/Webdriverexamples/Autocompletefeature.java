package Webdriverexamples;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Autocompletefeature {
	public static void main(String[] args) throws InterruptedException {
		String expectedTitle = "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in";
		System.setProperty("webdriver.edge.driver","C:\\jarfiles\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("http://www.amazon.in");

		Thread.sleep(3000);
		
		By amazon_SearchBox_locator =By.id("twotabsearchtextbox");
		 WebElement amazon_SearchBox_element = driver.findElement(amazon_SearchBox_locator);
		 amazon_SearchBox_element.sendKeys("Dates"); // action taken
		
		 
		 for(int i=1;i<=3;i++)
		 {
		 amazon_SearchBox_element.sendKeys(Keys.ARROW_DOWN);
		 Thread.sleep(3000);
		 }
		 amazon_SearchBox_element.sendKeys(Keys.ENTER);
		 Thread.sleep(3000);
		 driver.close();
		 
		 
		
		
		

}
}