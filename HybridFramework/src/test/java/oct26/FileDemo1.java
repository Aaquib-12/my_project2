package oct26;

import java.io.File;
import java.io.IOException;

public class FileDemo1 {

	public static void main(String[] args) throws IOException  {
		
		
		   File f= new File("C:\\jarfiles\\abc.txt");
           System.out.println(f.createNewFile());
           System.out.println("End of Program");
	
		
		
	}

}
