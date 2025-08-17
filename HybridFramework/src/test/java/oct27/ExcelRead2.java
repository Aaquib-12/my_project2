package oct27;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead2 {

	public static void main(String[] args) throws IOException {

		FileInputStream  fis = new FileInputStream("C:\\Users\\computer\\Desktop\\practise.xlsx");
		XSSFWorkbook wb= new XSSFWorkbook(fis);
		XSSFSheet ws = wb.getSheet("Sheet3");
		
		Row row=null;
		Cell cell=null;
		for(int i=0;i<=ws.getLastRowNum();i++)
		{
			
		      row= ws.getRow(i);
	          	
		for(int j=0;j<row.getLastCellNum();j++)
		{
			
			   cell= row.getCell(j);
			
			   if(cell.getCellType()==CellType.STRING)
			   {
				   System.out.println(cell.getStringCellValue() + " is a String");
			   }
			   else if(cell.getCellType()==CellType.NUMERIC)
			   {
				   System.out.println((int)cell.getNumericCellValue()+ " is a Number");
			   }
			   else if(cell.getCellType()==CellType.BOOLEAN)
			   {
				   System.out.println(cell.getBooleanCellValue()+ " is a Boolean");
			   }
		}
		}
	}

}
