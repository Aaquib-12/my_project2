package oops;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Exception4 {
	
public static void main(String[] args) throws Exception {
	String filepath = "E://Aaquib.xlsx";
	try {
	FileInputStream instream = new FileInputStream (filepath);
	
	}
	catch(Exception e)
	{
		e.printStackTrace();
		System.out.println(e.getMessage());
	}
	
	
		FileInputStream instream1 = new FileInputStream (filepath);
		
		
		
			
		
	
	System.out.println("All Good");
	
}

}
