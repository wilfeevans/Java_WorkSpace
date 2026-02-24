package ExcelSheet;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class EWrite {

	public static void main(String[] args) throws IOException
	{
	
		FileOutputStream fos= new FileOutputStream("D:\\selenium_excel_write.xlsx");
		XSSFWorkbook workbook= new XSSFWorkbook();
		XSSFSheet sheet= workbook.createSheet("Emp");
		
		Object[][] emp= {
				
				{"Emp_Name","Emp_Age","Emp_Salary"},
				{"Wilfred","23","345567"},
				{"Alex","65","87899"},
				{"Antony","56","67778"},
				{"Aayush","34","6535356"},
			};
		
		int rowcount=emp.length;
		int columncount=emp[0].length;
		
		System.out.println("RowCount:" +rowcount);
		System.out.println("ColumnCount:" +columncount);
		
		for(int i=0; i<rowcount; i++)
		{
			XSSFRow row= sheet.createRow(i);     
			for(int j=0; j<columncount; j++)
			{
				XSSFCell cell= row.createCell(j);
				Object value=emp[i][j];
				
				if(value instanceof String)
				{
					cell.setCellValue((String)value);
				}
				
				else if(value instanceof Number)
				{
					cell.setCellValue((Integer)value);
				}
				
				else if(value instanceof Boolean)
				{
					cell.setCellValue((Boolean)value);
				}
					
				
			}
		}
		
		workbook.write(fos);
		workbook.close();
		System.out.println("Excel Written Successfully");
		
		
		
		

	}

}
