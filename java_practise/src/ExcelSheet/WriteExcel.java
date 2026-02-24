package ExcelSheet;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteExcel {

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		
		XSSFWorkbook workbook= new XSSFWorkbook();
		XSSFSheet sheet=workbook.createSheet("Emp");
		
		Object emp[][] = { {"Emp_Name", "Age","Phone"},
		            {"Sam", "34","768464536"},
		            {"Dane", "23","736363367"},
		            {"Lane", "43","736373737"}
		             
		};
		
		int row= emp.length;
		int column= emp[0].length;
		System.out.println(row);
		System.out.println(column);
		
		for(int r=0; r<4; r++)
		{
			  XSSFRow rows=sheet.createRow(r);
			for(int c=0; c<3; c++)
			{
				XSSFCell cells= rows.createCell(c);
				Object value= emp[r][c];
				
				if(value instanceof String)
					cells.setCellValue((String)value);
				else if(value instanceof Integer)
					cells.setCellValue((Integer) value);
				else if(value instanceof Boolean)
					cells.setCellValue((Boolean) value);
				
			}
			
		}
		
		File file= new File("D:\\selenium_excel123.xlsx  ");
		FileOutputStream fos= new FileOutputStream(file);
		workbook.write(fos);
		workbook.close();
		System.out.println("File written successfully");
		
		
		
		
		
		
		
		

	}

}
