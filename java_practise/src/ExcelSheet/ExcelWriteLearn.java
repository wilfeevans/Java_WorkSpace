package ExcelSheet;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriteLearn {

	public static void main(String[] args) throws IOException 
	{
	
		 FileOutputStream fos= new FileOutputStream("D:\\selenium_excel_writing.xlsx");
		 
		 XSSFWorkbook workbook= new XSSFWorkbook();
		 XSSFSheet sheet = workbook.createSheet("employee");
		 
		 
		 Object[][] emp= {
				 
				 {"Emp_Name","Emp_Age","Emp_Salary","Emp_Rank"},
				 {"Wilfred",34,45000,4},
				 {"Sam",24,56000,5},
				 {"David",56,79000,2}
				 
		 };
		 
		
		 int rowcount= emp.length;
		 int columncount = emp[0].length;
		 
		 System.out.println("Row Count:" +rowcount);
		 System.out.println("Column Count:" +columncount);
		 
		 for(int i=0;i<rowcount;i++)
		 {
			     XSSFRow row = sheet.createRow(i);
			 for(int j=0;j<columncount;j++)
			 {
				   XSSFCell cell =row.createCell(j);
				   Object value = emp[i][j];
				   
				   if(value instanceof String)
				   {
					   cell.setCellValue((String)value);
					   
				   }
				   
				   else if(value instanceof Integer)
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
		System.out.println("File Created Successfully");
		

	}

}
