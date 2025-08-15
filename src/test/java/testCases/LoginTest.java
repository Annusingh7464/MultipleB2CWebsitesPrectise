package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import baseClass.BaseClass;
import pages.LoginPage;

public class LoginTest extends BaseClass
{
	public WebDriver driver ; 
	
	public LoginTest()
	{
		super();
	}
	
    @BeforeMethod
	public void tearUp()
	{
    	driver = initilizeBrowser(propFile.getProperty("browser"));
    	
	}
	
    @AfterMethod
	public void tearDown()
	{
		if(driver != null)
		{
			driver.quit();
		}
			
	}
	@Test()
	public void dummyTest()
	{
		
		
	}
	
}
