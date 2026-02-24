package ExcelSheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReaders {

	public static void main(String[] args) throws IOException
	{
	
		FileInputStream fis= new FileInputStream("D:\\selenium_excel.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
	    XSSFSheet sheet = workbook.getSheet("sheet1");
	    
	    int rowcount = sheet.getLastRowNum();
	    int columncount = sheet.getRow(0).getLastCellNum();
	    
	    for(int i=0; i<rowcount; i++)
	    {
	    	        XSSFRow row =sheet.getRow(i);
	    	for(int j=0; j<columncount; j++)
	    	{
	    		     XSSFCell cell = row.getCell(j);
	    		     
	    		     switch(cell.getCellType())
	    		     {
	    		     case STRING:
	    		    	   
	    		    	 System.out.print(cell.getStringCellValue() +"   ");
	    		    	 break;
	    		    	 
	    		     case NUMERIC:
	    		    	 
	    		    	 System.out.print(cell.getNumericCellValue());
	    		    	 break;
	    		    	 
	    		     case BOOLEAN:
	    		    	 
	    		    	 System.out.print(cell.getBooleanCellValue());
	    		    	 break;
	    		    	 
	    		     default:
	    		    	 
	    		    	   System.out.println("No Data Type Available");
	    		           break;
	    		     }
	    		     
	    		    
	    	}
	    	 System.out.println();
	    }
	    
		
		
		
		
		
	}

}
