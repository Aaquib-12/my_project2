package Methods;

public class ChromeBrowser implements WebDriver {

	@Override
	public void get() {
		System.out.println("Get method by Chrome Driver");
		
	}

	@Override
	public void click() {
		System.out.println("Click method by Chrome Driver");
		
	}
	public void Screenshot() {
		System.out.println("Screenshot method by Chrome Driver");
		
	}
/*	public  void rightclick()
	{
		System.out.println("Right click by chrome");
	}
	*/
	public static void main(String[] args) {
		ChromeBrowser driver = new ChromeBrowser();
		driver.get();
		driver.click();
		driver.Screenshot();
		WebDriver.doubleclick();
		driver.rightclick();
		
	}
}
