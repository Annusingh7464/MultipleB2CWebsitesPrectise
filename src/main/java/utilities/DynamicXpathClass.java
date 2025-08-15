package utilities;


	import java.io.FileInputStream;
	import java.io.IOException;
	import java.util.Properties;

	 public class DynamicXpathClass 
	 {

	    private static Properties properties = new Properties();

	    public static void loadLocators(String siteName) 
	    {
	        String locateFilePath ="src//main//java//commonTestdataPropertiesFile//"+ siteName + "IndiqubeLocaters.properties";
	        try (FileInputStream fis = new FileInputStream(locateFilePath)) 
	        {
	            properties.clear(); // clear old locators
	            properties.load(fis);
	        } catch (IOException e) {
	            throw new RuntimeException("Locator file not found for site: " + siteName, e);
	        }
	    }

	    public static String getLocator(String fieldName) 
	    {
	        String locator = properties.getProperty(fieldName);
	        if (locator == null) 
	        {
	            throw new RuntimeException("Locator not found for field: " + fieldName);
	        }
	        return locator;
	    }
	}

	

