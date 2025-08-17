package Webdriverexamples;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class AlertExamples {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.edge.driver","C:\\jarfiles\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("https://demoqa.com/alerts");
		Thread.sleep(3000);
		
		By demoqa_alertbutton_locator = By.id("alertButton");
		WebElement demoqa_alertbutton_element = driver.findElement(demoqa_alertbutton_locator);
		demoqa_alertbutton_element.click();
		Thread.sleep(3000);
		
		 Alert alert= driver.switchTo().alert(); // As we cannot inspect OK so we switched to alert
		  String alertmsg=alert.getText();
		  System.out.println(alertmsg);
		  alert.accept();
		
	}

}
