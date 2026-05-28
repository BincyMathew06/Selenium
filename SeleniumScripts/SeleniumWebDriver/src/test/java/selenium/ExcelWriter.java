package selenium;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;



		public class ExcelWriter {
		    public static void main(String[] args) {
		        // Define file path
		        String filePath = "TestData.xlsx";
		        System.out.println(filePath);

		        // Create a new workbook
		        Workbook workbook = new XSSFWorkbook();
		        
		        // Create a sheet
		        Sheet sheet = workbook.createSheet("Employee Data");

		        // Sample data
		        String[][] data = {
		            {"ID", "Name", "Department"},
		            {"101", "John Doe", "IT"},
		            {"102", "Jane Smith", "HR"},
		            {"103", "Mike Johnson", "Finance"}
		        };

		        // Write data to the sheet
		        for (int rowNum = 0; rowNum < data.length; rowNum++) {
		            Row row = sheet.createRow(rowNum);
		            for (int colNum = 0; colNum < data[rowNum].length; colNum++) {
		                Cell cell = row.createCell(colNum);
		                cell.setCellValue(data[rowNum][colNum]);
		            }
		        }

		        // Auto-size columns for better visibility
		        for (int i = 0; i < data[0].length; i++) {
		            sheet.autoSizeColumn(i);
		        }

		        // Write to file
		        try (FileOutputStream fileOut = new FileOutputStream(new File(filePath))) {
		            workbook.write(fileOut);
		            System.out.println("Excel file created successfully at: " + filePath);
		        } catch (IOException e) {
		            e.printStackTrace();
		        } finally {
		            try {
		                workbook.close();
		            } catch (IOException e) {
		                e.printStackTrace();
		            }
		        }
		    }
		
	}


