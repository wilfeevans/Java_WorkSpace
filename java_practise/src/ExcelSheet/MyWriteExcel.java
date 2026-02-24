package ExcelSheet;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class MyWriteExcel {

	public static void main(String[] args) throws IOException 
	{
	    
	     FileOutputStream fos= new FileOutputStream("D:\\selenium_sample123.xlsx");
	     XSSFWorkbook workbook= new XSSFWorkbook();
	     XSSFSheet sheet= workbook.createSheet("emp");
		
	     Object emp[][]= { 
	    		 
	    		 {"emp_name","emp_age","emp_salary"},
	    		 {"Wilfred","23","43535"},
	    		 {"Aayush","56","53435"},
	    		 {"Antony","23","635356"}
	     };
	     
	     int rowcount= emp.length;
		 int columncount= emp[0].length;
		 
		 for(int i=0; i<rowcount; i++)
		 {
			  XSSFRow row=sheet.createRow(i);
			  
			  for(int j=0; j<columncount; j++)
			  {
				  XSSFCell cell= row.createCell(j);
				  Object value= emp[i][j];
				  
				  if(value instanceof String)
				  {
					  cell.setCellValue((String) value);
				  }
				  
				  else if(value instanceof Number)
				  {
					  cell.setCellValue((Integer) value);
				  }
				  
				  if(value instanceof Boolean)
				  {
					  cell.setCellValue((boolean) value);
				  }
				  
			  }
			  
		 }
		
		workbook.write(fos);
		workbook.close();
		System.out.println("File written successfully");
		
		

	}

}
