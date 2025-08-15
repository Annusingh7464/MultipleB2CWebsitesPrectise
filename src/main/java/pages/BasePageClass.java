package pages;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import utilities.ExcelReader;

	public class BasePageClass {
	    protected WebDriver driver;
	    private String filePath = "src/test/resources/TestData.xlsx";
	    private String sheetName = "Scenarios";

	    public BasePageClass(WebDriver driver) {
	        this.driver = driver;
	    }

	    public WebElement getElement(String websiteName, String scenarioName) {
	        String locator = getLocatorFromExcel(websiteName, scenarioName);
	        return driver.findElement(By.xpath(locator));
	    }

	    private String getLocatorFromExcel(String websiteName, String scenarioName) {
	        int rowCount = ExcelReader.getRowCount(filePath, sheetName);

	        for (int i = 1; i <= rowCount; i++) {
	            String site = ExcelReader.getCellValue(filePath, sheetName, i, 0);
	            String scenario = ExcelReader.getCellValue(filePath, sheetName, i, 1);
	            String xpath = ExcelReader.getCellValue(filePath, sheetName, i, 2);

	            if (site.equalsIgnoreCase(websiteName) && scenario.equalsIgnoreCase(scenarioName)) {
	                return xpath;
	            }
	        }
	        throw new RuntimeException("Locator not found for " + websiteName + " - " + scenarioName);
	    }
	}

}
