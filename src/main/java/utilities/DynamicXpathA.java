package utilities;

public class DynamicXpathA 
{

	    /**
	     * This method replaces placeholders in XPath with given values.
	     * Example: //button[text()='{TEXT}'] → //button[text()='Login']
	     *
	     * @param xpathPattern XPath string with placeholders
	     * @param values       Values to replace placeholders in order
	     * @return final XPath string
	     */
	        public static String getXpath(String xpathPattern, String... values) 
	        {
	        String finalXpath = xpathPattern;
	        for (String value : values) 
	        {
	            finalXpath = finalXpath.replaceFirst("\\{.*?\\}", value);
	        }
	        return finalXpath;
	    }
	}



