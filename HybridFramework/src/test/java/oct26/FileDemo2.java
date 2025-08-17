package oct26;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileDemo2 {

	public static void main(String[] args) throws IOException {

		
		SimpleDateFormat simpledateformat= new SimpleDateFormat("yyyy-mm-d HH:mm:s");
		  String Date = simpledateformat.format(new Date());
           Date =Date.replace(":", "-");
		
           File f= new File("C:\\jarfiles\\"+"xyz"+Date+".txt");
           System.out.println(f.createNewFile());
           System.out.println("End of Program");
		
	}

}