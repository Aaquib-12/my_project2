package oct26;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FolderDemo2 {

	public static void main(String[] args)  {

		SimpleDateFormat simpledateformat= new SimpleDateFormat("yyyy-mm-dd HH:mm:ss");
		 
		String Date = simpledateformat.format(new Date());
		
		  Date= Date.replace(":", "-");
		
		    File folder = new File("C:\\jarfiles\\"+"monu"+Date);
	        System.out.println(folder.mkdir());
	        System.out.println("End of Program");
	        
		    
	}
}
