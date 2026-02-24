package ExcelSheet;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriting {

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		
		
		XSSFWorkbook workbook= new XSSFWorkbook();
		XSSFSheet sheet=workbook.createSheet("Emp");
		
		Object emp[][]= {  {"Emp_Name", "Age", "Phone"},
				           {"Sam", "43", "6373647477"},
				           {"Learn", "23", "7363647484"},
				           {"Ken", "76", "7473538578"},
				           {"Jack", "43", "874874834347"},
				           {"Hack", "31", "793643746374"}
				
			};
		
		int row= emp.length;
		int column= emp[0].length;
		
		System.out.println("Rows:" + row);
		System.out.println("Column:" +column);
		
		/*for(int r=0; r<row; r++)
		{
			XSSFRow rows=sheet.createRow(r);
			
			for(int c=0; c<column; c++)
			{
				
				XSSFCell cells=rows.createCell(c);
				Object value= emp[r][c];
				*/
		int rowcount=0;
		for(Object empdata[]:emp)
			{
			XSSFRow rows=sheet.createRow(rowcount++);
			
			int columncount=0;
			for(Object value :empdata)
			{
				XSSFCell cells=rows.createCell(columncount++);
			
		
		
				if(value instanceof String)
				    cells.setCellValue((String) value);
				
				else if(value instanceof Integer)
					cells.setCellValue((Integer) value);
				
				else if(value instanceof Boolean)
					cells.setCellValue((Boolean)value);
			}
		}
		
		
		File file= new File("D:\\selenium_excel_write.xlsx   ");
		FileOutputStream fos= new FileOutputStream(file);
		workbook.write(fos);
		workbook.close();
		System.out.println("File Generated successfully");
		

		
		
		
		
		
		
		

	}

}
