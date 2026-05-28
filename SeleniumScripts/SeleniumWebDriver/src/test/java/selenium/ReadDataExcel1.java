package selenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataExcel1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//using Switch from Whatsapp
		
		
		FileInputStream file1=new FileInputStream("/Users/bincymathew/Desktop/ReadData.xlsx");
		
		XSSFWorkbook workbook=new XSSFWorkbook(file1);
		
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		
		int rows=sheet.getLastRowNum();
		
		System.out.println(rows);
		
		int columns=sheet.getRow(0).getLastCellNum();
		
		System.out.println(columns);
		
		for(int i=0;i<rows;i++) {
			
			XSSFRow Currentrow=sheet.getRow(i);
			
			for(int j=0;j<columns;j++) {
				
				String Data=Currentrow.getCell(j).toString();
				
				System.out.print(Data);
			}
			
			System.out.println();
		}
	}

}
