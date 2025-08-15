package utilities;

	import org.apache.poi.ss.usermodel.*;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	import java.io.FileInputStream;
	import java.io.IOException;

	public class ExcelReaderClass 
	{

	    public static String getCellValue(String filePath, String sheetName, int rowNumber, int cellNumber) 
	    {
	        String cellValue = null;
	        try (FileInputStream fis = new FileInputStream(filePath);
	             Workbook workbook = new XSSFWorkbook(fis)) 
	        {

	            Sheet sheet = workbook.getSheet(sheetName);
	            Row row = sheet.getRow(rowNumber);
	            Cell cell = row.getCell(cellNumber);

	            if (cell != null) {
	                cellValue = cell.toString().trim();
	            }

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        return cellValue;
	    }

	    public static int getRowCount(String filePath, String sheetName) {
	        int rowCount = 0;
	        try (FileInputStream fis = new FileInputStream(filePath);
	             Workbook workbook = new XSSFWorkbook(fis)) {

	            Sheet sheet = workbook.getSheet(sheetName);
	            rowCount = sheet.getLastRowNum();

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        return rowCount;
	    }
	}


