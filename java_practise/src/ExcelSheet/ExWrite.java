package ExcelSheet;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExWrite {

	public static void main(String[] args) throws IOException 
	{
		
		XSSFWorkbook workbook= new XSSFWorkbook();
 		XSSFSheet sheet = workbook.createSheet("emp");
 		
 		Object emp[][]= {
 				{"emp_name","emp_age","emp_salary"},
 				{"Wilfred","23","234445"},
 				{"Aayush","54","65666"},
 				{"Antony","23","52452"},		
 			};
 		
      int rowcount = emp.length;
      int columncount = emp[0].length;
      
      
      for(int i=0; i<rowcount; i++)
      {
          XSSFRow row= sheet.createRow(i);
    	  for(int j=0; j<columncount; j++)
    	  {
            XSSFCell cell= row.createCell(j);
                   Object value = emp[i][j];
                   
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
              	     cell.setCellValue((boolean)value);
                 }
            
    	  }
      }
      
 		FileOutputStream fos= new FileOutputStream("D:\\selenium_excel_write.xlsx");
 		workbook.write(fos);
 		workbook .close();
 		System.out.println("Excel File Created Successfully");
 	}

}
