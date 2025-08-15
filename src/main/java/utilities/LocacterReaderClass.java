package utilities;


	import org.apache.poi.ss.usermodel.*;
	import java.io.File;
	import java.io.FileInputStream;
	import java.util.HashMap;
	import java.util.Map;

	public class LocacterReaderClass {

	    private static Map<String, String[]> locatorsMap = new HashMap<>();

	    // Load locators into memory (run once)
	    public static void loadLocators(String filePath) {
	        try (FileInputStream fis = new FileInputStream(new File(filePath))) {
	            Workbook workbook = WorkbookFactory.create(fis);
	            Sheet sheet = workbook.getSheetAt(0);

	            for (Row row : sheet) {
	                if (row.getRowNum() == 0) continue; // skip header

	                String pageName = row.getCell(0).getStringCellValue();
	                String elementName = row.getCell(1).getStringCellValue();
	                String locatorType = row.getCell(2).getStringCellValue();
	                String locatorValue = row.getCell(3).getStringCellValue();

	                String key = pageName + "." + elementName; // e.g., LoginPage.loginButton
	                locatorsMap.put(key, new String[]{locatorType, locatorValue});
	            }
	            workbook.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Get locator type and value for a specific element
	    public static String[] getLocator(String pageName, String elementName) {
	        return locatorsMap.get(pageName + "." + elementName);
	    }
	}



