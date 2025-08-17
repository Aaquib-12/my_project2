package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage extends BasePage {

@FindBy(xpath="//input[@name='username']")
WebElement usernametextbox;

@FindBy(xpath="//input[@name='password']")
WebElement passwordtextbox;

@FindBy(xpath="//input[@name='re_password']")
WebElement confirmpasswordtextbox;

@FindBy(xpath="//input[@name='full_name']")
WebElement Fullnametextbox;

@FindBy(xpath="//input[@name='email_add']")
WebElement EmailAdresstextbox;

@FindBy(xpath="//img[@id='captcha']")
WebElement CaptchaImage;

@FindBy(xpath="//input[@name='captcha']")
WebElement CaptchaTextbox;

@FindBy(xpath="//input[@name='tnc_box']")
WebElement TermsAndConditionCheckbox;

@FindBy(xpath="//input[@name='Submit']")
WebElement Registerbutton;


public RegistrationPage()
{
	
	PageFactory.initElements(driver, this);
}


public void usernametextbox(String text)
{
	usernametextbox.sendKeys(text);
	
}
	
public void passwordtextbox(String text)
{
	passwordtextbox.sendKeys(text);
	
}
public void confirmpasswordtextbox(String text)
{
	confirmpasswordtextbox.sendKeys(text);
	
}
public void Fullnametextbox(String text)
{
	Fullnametextbox.sendKeys(text);
	
}
public void EmailAdresstextbox(String text)
{
	EmailAdresstextbox.sendKeys(text);
	
}
	
public void CaptchaImage(String text)
{
	CaptchaImage.sendKeys(text);
	
}

public void CaptchaTextbox(String text)
{
	CaptchaTextbox.sendKeys(text);
	
}


public void TermsAndConditionCheckbox()
{
	TermsAndConditionCheckbox.click();
	
}

public void Registerbutton()
{
	Registerbutton.click();
}

}
