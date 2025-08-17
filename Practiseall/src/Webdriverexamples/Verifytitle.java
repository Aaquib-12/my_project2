package Webdriverexamples;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Verifytitle {
	public static void main(String[] args) {
		String expectedTitle = "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in";
		System.setProperty("webdriver.edge.driver","C:\\jarfiles\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("http://www.amazon.in");
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		if(actualTitle.equals(expectedTitle))
			System.out.println("Test case Pass");
		else
			System.out.println("Test case Fail");
		driver.close();
		
		
		
	}

}
