package oct26;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FolderDemo1 {

	public static void main(String[] args) {
		
		File folder=new File("C:\\jarfiles\\monu");
		System.out.println(folder.mkdir());
		System.out.println("End of Program");
		

	}

}
