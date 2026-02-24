package ExcelSheet;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead {

	public static void main(String[] args) throws IOException
	{
		// TODO Auto-generated method stub
		
		File file= new File("D:\\selenium_excel.xlsx");
		FileInputStream  fis= new FileInputStream(file);
		
		XSSFWorkbook workbook= new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		
		int rowcount= sheet.getLastRowNum();
		int columncount= sheet.getRow(0).getLastCellNum();
		System.out.println("Rowcount:" + rowcount);
		System.out.println("Columncount:" + columncount);
		
		for(int r=0; r<=rowcount; r++)
		{
			XSSFRow row=sheet.getRow(r);
			
			for(int c=0; c<columncount; c++)
			{
				XSSFCell cell= row.getCell(c);
				
				switch(cell.getCellType())
				{
				case STRING:
					System.out.println(cell.getStringCellValue());
					break;
					
				case NUMERIC:
					System.out.println(cell.getNumericCellValue());
					break;
					
				case BOOLEAN:
					System.out.println(cell.getBooleanCellValue());
					break;
									
				}
				
				
			}
			
			System.out.println();
		}
		

		
		
		
		
		
		
		
		

	}

}
