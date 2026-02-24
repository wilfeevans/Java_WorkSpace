package ExcelSheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class EXREADS {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fis= new FileInputStream("D:\\selenium_excel.xlsx");
		XSSFWorkbook workbook= new XSSFWorkbook(fis);
		XSSFSheet sheet= workbook.getSheet("sheet1");
		
		int row= sheet.getLastRowNum();
		int column= sheet.getRow(0).getLastCellNum();
		System.out.println("Row Count:" +row);
		System.out.println("Column Count:" +column);
		
		for(int i=1; i<row;i++)
		{
			XSSFRow rows= sheet.getRow(i);
			for(int j=0; j<column; j++)
			{
				XSSFCell cell= rows.getCell(j);
				
				switch(cell.getCellType())
				{
				case STRING :
				  System.out.println(cell.getStringCellValue());
					break;
					
				case NUMERIC:
					System.out.println(cell.getNumericCellValue());
					break;
					
				case BOOLEAN:
					System.out.println(cell.getBooleanCellValue());
					break;
					
				default:
					System.out.println("Cell Type not defined");
					break;
				}
			}
		}
		
		
		
		
		

	}

}
