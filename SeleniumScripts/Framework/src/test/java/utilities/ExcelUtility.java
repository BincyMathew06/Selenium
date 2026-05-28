package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	public FileInputStream file;
	public FileOutputStream fo;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public CellStyle style;
	
	String path;
	
	public ExcelUtility(String path)
	{
		
		this.path=path;
	}
	
	public int getRowCount(String sheetName) throws IOException {
		
		file=new FileInputStream(path);
		workbook=new XSSFWorkbook(file);
		sheet= workbook.getSheet(sheetName);
		int rowCount=sheet.getLastRowNum();
		
	    workbook.close();
	    file.close();
		return rowCount;
		
	}
	
	public int getCellCount(String sheetName ,int rownum) throws IOException {
		
		file=new FileInputStream(path);
		workbook=new XSSFWorkbook(file);
		sheet= workbook.getSheet(sheetName);
		int CellCount=sheet.getRow(rownum).getLastCellNum();
	    workbook.close();
	    file.close();
		return CellCount;
		
	}
	
public String getCellData(String sheetName ,int rownum ,int colnum) throws IOException {
		
		file=new FileInputStream(path);
		workbook=new XSSFWorkbook(file);
		sheet= workbook.getSheet(sheetName);
		row=sheet.getRow(rownum);
		cell=row.getCell(colnum);
		
		DataFormatter formatter=new DataFormatter();
		String data;
	   
	    
	    try {
	    	
	    	data= formatter.formatCellValue(cell);
	    	
	    }
	    
	    catch(Exception e ) {
	    	
	    	data="";
	    }
	    
	    workbook.close();
	    file.close();
		return data;
		
	}



public void setCellData(String sheetName ,int rownum ,int colnum ,String data) throws IOException {
	
	File xlfile=new File(path);
	
	if(!xlfile.exists()) {
		
		workbook=new XSSFWorkbook();
		fo=new FileOutputStream(path);
		workbook.write(fo);
	}
	
	file=new FileInputStream(path);
	workbook=new XSSFWorkbook(file);
	//sheet= workbook.getSheet(sheetName);
	
	if (workbook.getSheetIndex(sheetName)==-1)// if sheet not exists create new sheet
	{
		
		workbook.createSheet(sheetName);
	}
	sheet=workbook.getSheet(sheetName);
	row=sheet.getRow(rownum);
	cell=row.getCell(colnum);
	cell.setCellValue(data);
	fo=new FileOutputStream(path);
	workbook.write(fo);
	 workbook.close();
	  file.close();
	  fo.close();
	  
}

}
