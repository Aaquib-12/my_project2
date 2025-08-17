package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SearchHotelPage extends BasePage {

	
public SearchHotelPage()
{
	PageFactory.initElements(driver, this);

}
	
	
	
@FindBy(xpath="//select[@name='location']")
WebElement locationdropdown;
	
@FindBy(xpath="//select[@name='hotels']")
WebElement hoteldropdown;

@FindBy(xpath="//select[@name='room_type']")
WebElement roomtypedropdown;

@FindBy(xpath="//select[@name='room_nos']")
WebElement Noofroomsdropdown;

@FindBy(xpath="//input[@name='datepick_in']")
WebElement checkindatetextbox;

@FindBy(xpath="//input[@name='datepick_out']")
WebElement checkoutdatetextbox;

@FindBy(xpath="//select[@name='adult_room']")
WebElement adultsperroomdropdown;

@FindBy(xpath="//select[@name='child_room']")
WebElement childrensperroomdropdown;

@FindBy(xpath="//input[@name='Submit']")
WebElement searchbutton;


public void locationdropdown(String option)
{
	new Select(locationdropdown).selectByVisibleText(option);	
}
public void hoteldropdown(String option)
{
	new Select(hoteldropdown).selectByVisibleText(option);	
}
public void roomtypedropdown(String option)
{
	new Select(roomtypedropdown).selectByVisibleText(option);	
}
public void Noofroomsdropdown(String option)
{
	new Select(Noofroomsdropdown).selectByVisibleText(option);	
}

public void checkindatetextbox(String date)
{
	checkindatetextbox.clear();
	checkindatetextbox.sendKeys(date);
}

public void checkoutdatetextbox(String date)
{
	checkoutdatetextbox.clear();
	checkoutdatetextbox.sendKeys(date);
}
public void adultsperroomdropdown(String option)
{
       new Select(adultsperroomdropdown).selectByVisibleText(option);      
}

public void childrensperroomdropdown(String option)
{
       new Select(childrensperroomdropdown).selectByVisibleText(option);      
}

public void searchbutton()
{
	searchbutton.click();
}


}
