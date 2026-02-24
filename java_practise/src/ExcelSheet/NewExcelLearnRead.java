package ExcelSheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class NewExcelLearnRead {

	public static void main(String[] args) throws IOException 
	{
	
		FileInputStream fis= new FileInputStream("D:\\selenium_excel.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		
		int rowcount = sheet.getLastRowNum();
		int columncount = sheet.getRow(0).getLastCellNum();
		
		System.out.println("Row Count:" + rowcount);
		System.out.println("Column Count:" + columncount);
		
		for(int i=1; i<=rowcount ; i++)
		{
			 XSSFRow row = sheet.getRow(i);
			for(int j=0; j<columncount; j++)
			{
			  XSSFCell column = row.getCell(j);
			  
			 CellType cell = column.getCellType();
			  
			  switch (cell) {
			case STRING: {
				
			System.out.println(column.getStringCellValue());
				break;
			}
			
            case NUMERIC: {
				
            	System.out.println(column.getNumericCellValue());
				break;
			}
            
            case BOOLEAN: {
				
            	System.out.println(column.getBooleanCellValue());
				break;
			}
			
			
			default:
				throw new IllegalArgumentException("Unexpected value: " + cell);
			}
			  
			  
			}
		}
		
		
		
		
		
		
		
		
		
		
		

	}

}
