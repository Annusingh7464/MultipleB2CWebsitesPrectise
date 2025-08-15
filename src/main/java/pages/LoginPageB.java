package pages;

	import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.DynamicXpathUtil;
import utils.LocatorReader;

	public class LoginPageB 
	 
		{

	    WebDriver driver;

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void clickLoginButton(String buttonText) {
	        String[] locatorData = LocatorReader.getLocator("LoginPage", "loginButton");

	        String locatorType = locatorData[0];
	        String locatorValue = locatorData[1];

	        // If locator is XPath, replace placeholder
	        if (locatorType.equalsIgnoreCase("xpath")) {
	            locatorValue = DynamicXpathUtil.getXpath(locatorValue, buttonText);
	            driver.findElement(By.xpath(locatorValue)).click();
	        }
	        else if (locatorType.equalsIgnoreCase("id")) {
	            driver.findElement(By.id(locatorValue)).click();
	        }
	        // Add more locator types as needed
	    }
	}


