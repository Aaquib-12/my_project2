package Keywords;

import org.testng.Assert;

public class ValidationKeyword1 extends GenericKeyword{
	
	public void ValidateTitle(String expTitle)
	{
		Assert.assertEquals(driver.getTitle(), expTitle);
	}

}
