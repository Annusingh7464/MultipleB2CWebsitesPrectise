package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ScenariosExcelReaderClass 
{

       
	  public static List<Map<String, String>> getData(String excelFilePath, String sheetName) 
       {
        List<Map<String, String>> sheetData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(excelFilePath);
             Workbook workbook = new XSSFWorkbook(fis)) 
         {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet " + sheetName + " not found in " + excelFilePath);
            }

            // Read header row
            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                throw new RuntimeException("No header row found in sheet " + sheetName);
            }

            int totalRows = sheet.getPhysicalNumberOfRows();
            int totalCols = headerRow.getPhysicalNumberOfCells();

            // Read each row and store data
            for (int i = 1; i < totalRows; i++) {
                Row currentRow = sheet.getRow(i);
                if (currentRow == null) continue;

                Map<String, String> rowData = new LinkedHashMap<>();
                
                for (int j = 0; j < totalCols; j++) 
                {
                    Cell cell = currentRow.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    
                    cell.setCellType(CellType.STRING); // Ensure all values are strings
                    
                    rowData.put(headerRow.getCell(j).getStringCellValue(), cell.getStringCellValue());
                }
                sheetData.add(rowData);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return sheetData;
    }
}
