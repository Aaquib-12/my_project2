package Methods;

public class EdgeDriver implements WebDriver {

	@Override
	public void get() {
		System.out.println("Get method by Edge Driver");
		
	}

	@Override
	public void click() {
		System.out.println("Click method by Edge Driver");
		
	}
	public void takePicture() {
		System.out.println("takePicture method by Edge Driver");
		
	}
	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();
		driver.get();
		driver.click();
		driver.takePicture();
		
	}
}
