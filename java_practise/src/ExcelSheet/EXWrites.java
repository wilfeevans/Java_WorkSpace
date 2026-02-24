package ExcelSheet;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class EXWrites {

	public static void main(String[] args) throws IOException {
		
		FileOutputStream fos= new FileOutputStream("D:\\selenium_excel_planwrite.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook();
		XSSFSheet sheet= workbook.createSheet("emp");
		
		Object[][] emp= { 
				
				{"emp_name","emp_age","emp_salary","emp_address"},
				{"wilfred",23,2344555,"A33,parsn"},
				{"sam",33,2335535,"A33,parsns"},
				{"wilfred",23,23424345,"A33,parsnss"},
		};
		
		
		int row=emp.length;
		int column=emp[0].length;
		
		for(int i=0; i<row; i++)
		{
			XSSFRow rows= sheet.createRow(i);
			
			for(int j=0; j<column; j++)
			{
				
				   XSSFCell cell= rows.createCell(j);
				  Object value= emp[i][j];
				
				  if(value instanceof String)
				  {
					  cell.setCellValue((String)value);
				  }
				  
				  else if(value instanceof Number)
				  {
					  cell.setCellValue((Integer) value);
				  }
				  
				  else if(value instanceof Boolean)
				  {
					  cell.setCellValue((Boolean) value);
				  }
				  
				  else
				  {
					  System.out.println("value is not defined");
				  }
			}
					
		}
		
    workbook.write(fos);
	workbook.close();	
	System.out.println("Excel Written Successfully");	
		

	}

}
