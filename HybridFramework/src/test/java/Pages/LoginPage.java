package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

	
public LoginPage()
{
	PageFactory.initElements(driver, this);
}
	
	
@FindBy(xpath="//input[@name='username']")
WebElement usernametextbox;
	
@FindBy(xpath="//input[@name='password']")
WebElement passwordtextbox;

@FindBy(xpath="//input[@name='login']")
WebElement loginbutton;

@FindBy(xpath="//a[text()='New User Register Here']")
WebElement registrationlink;


public void usernametextbox(String text)
{
	usernametextbox.sendKeys(text);	
	test.info("Entered Text"+text);
}

public void passwordtextbox(String text)
{
	passwordtextbox.sendKeys(text);	
	test.info("Entered Text"+text);
}

public void loginbutton()
{
	loginbutton.click();
	test.info("Clicked Login Button");
}

public void registrationlink()
{
	registrationlink.click();
	test.info("Clicked Registration Button");
}



}
