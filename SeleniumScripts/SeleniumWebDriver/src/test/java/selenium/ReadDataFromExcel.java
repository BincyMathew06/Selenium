package selenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ReadDataFromExcel {

	public static void main(String[] args) throws IOException {

		
		FileInputStream file1=new FileInputStream("/Users/bincymathew/Desktop/ReadData.xlsx");
		
        XSSFWorkbook workbook =new XSSFWorkbook(file1);
        
        XSSFSheet sheet1= workbook.getSheet("Sheet1");
        
        //workbook.getSheetAt(0);
    
       
        int rows=sheet1.getLastRowNum();
        
        System.out.println(rows); //5
        
        int columns=sheet1.getRow(0).getLastCellNum();

        System.out.println(columns); //4
        
        //print 3rd row colum 1
        
        System.out.println(sheet1.getRow(3).getCell(0).toString());
        
        //print 3rd row column2
        
        System.out.println(sheet1.getRow(3).getCell(2).toString());
        
        for(int i=0; i<=rows;i++) {
        	
        	XSSFRow CurrentRow=sheet1.getRow(i);
        	
        	for(int j=0;j<columns;j++) {
        		
        		String Data=CurrentRow.getCell(j).toString();
        		
        		System.out.print(Data+ "    ");
        		
        	}
        	
        	System.out.println();
        }
        
       workbook.close();
       file1.close();
	}

}
