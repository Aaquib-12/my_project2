package Keywords;


import org.testng.Assert;



public class ValidationKeyword extends GenericKeyword{
	
	public void validatetitle(String expTitle)
	{
		Assert.assertEquals(driver.getTitle(),expTitle);
	}

}
