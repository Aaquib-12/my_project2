package Methods;

import java.util.Scanner;

public class TestAPP {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Browser Name");
		String Browsername = scan.next();
		WebDriver driver;
		if(Browsername.equals("chrome"))
		{
		 driver = new ChromeBrowser();
		driver.get();
		driver.click();
		//driver.takePicture();
		}
		else
		{
		driver = new EdgeDriver();
		driver.get();
		driver.click();
		//driver.Screenshot();
		}
		
	}

}
