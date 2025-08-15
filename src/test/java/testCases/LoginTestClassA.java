package testCases;

	

	import baseClass.BaseClass;
	import org.testng.annotations.Parameters;
	import org.testng.annotations.Test;

	public class LoginTestClassA  extends BaseTest {

	    @Test
	    @Parameters("siteName")
	    public void testLogin(String siteName) throws Exception {
	        // Read test data for this site from Excel
	        String username = excelReader.getCellValue(siteName, "Login", "username");
	        String password = excelReader.getCellValue(siteName, "Login", "password");

	        driver.get(config.getProperty(siteName + "_url"));
	        pages.loginPage.login(username, password);
	    }
	}


}
