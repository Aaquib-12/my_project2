package Oct2;

import org.openqa.selenium.firefox.FirefoxDriver;

//import org.openqa.selenium.edge.EdgeDriver;

//import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowsersLaunch {

	public static void main(String[] args) {
		
		//WebDriverManager.chromedriver().setup();
		//new ChromeDriver();
		
	//	WebDriverManager.edgedriver().setup();
	//	new EdgeDriver();
		
		WebDriverManager.firefoxdriver().setup();
		new FirefoxDriver();
		

	}

}
