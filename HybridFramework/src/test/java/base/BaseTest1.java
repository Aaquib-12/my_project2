package base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.BeforeTest;

public class BaseTest1 {
	
	public FileInputStream fis;
	public Properties configProperties;

	@BeforeTest
	
	public void beforetest() throws IOException
	{
		
		fis=new FileInputStream("src\\test\\resources\\properties\\config.properties");
		configProperties= new Properties();
		configProperties.load(fis);
		
		
	}
	

}
