package ExcelSheet;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class NewExcelLearnWrite {

	public static void main(String[] args) throws IOException 
	{
	
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Login");
		
		Object[][] emp = {
			
				{"Emp_Name","Emp_Age","Emp_Salary"},
				{"Wilfred",34,45000},
				{"Sam",23, 65000},
				{"Francis",43, 69000}
		};
		
		int rowsize = emp.length;	
		int columnsize =   emp[0].length;
		
		System.out.println("Row :" + rowsize);
		System.out.println("Column :" +columnsize);
		
		for(int i=0 ; i<rowsize; i++)
		{
			    XSSFRow row = sheet.createRow(i);
			for(int j=0; j<columnsize; j++)
			{
				XSSFCell column = row.createCell(j);
				
				Object value =  emp[i][j];
				
				if(value instanceof String)
				{
					column.setCellValue((String)value);
				}
				 
				else if(value instanceof Integer)
				{
					column.setCellValue((Integer)value);
				}
				
				else if(value instanceof Boolean)
				{
					column.setCellValue((Boolean)value);
				}
				
				  
				
			}
		}
		
		FileOutputStream fos= new FileOutputStream("D:\\newLionSheet.xlsx");
		workbook.write(fos);
		workbook.close();
		System.out.println("Excel Sheet Created Successfully");

	}

}
