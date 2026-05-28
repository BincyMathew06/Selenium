package selenium;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritetoExistingFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*		
		FileInputStream fis = new FileInputStream("TestData.xlsx");
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheetAt(0); // Get first sheet

		int lastRowNum = sheet.getLastRowNum();
		Row newRow = sheet.createRow(lastRowNum + 1);
		newRow.createCell(0).setCellValue("104");
		newRow.createCell(1).setCellValue("Alice Brown");
		newRow.createCell(2).setCellValue("Marketing");

		// Save changes
		FileOutputStream fos = new FileOutputStream("TestData.xlsx");
		workbook.write(fos);
		fis.close();
		fos.close();

	}
*/
}
}