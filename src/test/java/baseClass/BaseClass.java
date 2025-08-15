package baseClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.BeforeSuite;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ReuseableMethods;

public class BaseClass 
{
	public WebDriver driver ;
	public Properties propFile ;
	
	public BaseClass()
	{
		propFile = new Properties();
		File file = new File(System.getProperty("user.dir")+"//src//main//java//commonTestdataPropertiesFile//CommonTestData.properties");
		
		try {
			
			FileInputStream fis = new FileInputStream(file);
			propFile.load(fis);
		} catch (Throwable e) {
			
			e.printStackTrace();
		}
	}
	
	public WebDriver initilizeBrowser(String browser)
	{
		
		if(browser.equalsIgnoreCase("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--start-maximized");
			driver = new ChromeDriver(options);
			
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			FirefoxOptions options = new FirefoxOptions();
			options.addArguments("--start-maximized");
			driver = new FirefoxDriver(options);
		}
		else if(browser.equalsIgnoreCase("explorel"))
		{
			
			WebDriverManager.edgedriver().setup();
			EdgeOptions options = new EdgeOptions();
			options.addArguments("--start-maximized");
			driver = new EdgeDriver(options);
		}
		
			driver.get(propFile.getProperty("url"));
			ReuseableMethods.implicitlyWaitTime(driver);
		    return driver;
	}
	@BeforeSuite
	public void setup() 
	{
	    LocatorReader.loadLocators("src/test/resources/Locators.xlsx");
	}


}
