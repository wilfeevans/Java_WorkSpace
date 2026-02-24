package ExcelSheet;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReading {

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		
		File file=new File("D:\\selenium_excel.xlsx");
		FileInputStream fis= new FileInputStream(file);
		
		XSSFWorkbook workbook= new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		
		int rows=sheet.getLastRowNum();
		int columns= sheet.getRow(0).getLastCellNum();
		
		System.out.println("Rows:" + rows);
		System.out.println("Columns:" + columns);
		
		for(int r=0; r<rows; r++)
		{
			  XSSFRow row=sheet.getRow(r);
			  
			for(int c=0;c<columns; c++)
			{
				XSSFCell column=row.getCell(c);
				
				switch(column.getCellType())
				{
				
				case STRING:
					System.out.println(column.getStringCellValue());
					break;
					
				case NUMERIC:
					System.out.println(column.getNumericCellValue());
					break;
					
				case BOOLEAN:
					System.out.println(column.getBooleanCellValue());
					break;
					
				
				
				}
			}
			
			System.out.println();
		}
		
		
		
		
		
		
		

	}

}
