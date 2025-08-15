package pages;

import org.openqa.selenium.WebDriver;

	public class LoginPageClassA  extends BasePageClass
	{

	    public LoginPageClassA(WebDriver driver) 
	    {
	        super(driver);
	    }

	    public void enterUsername(String websiteName, String username) {
	        getElement(websiteName, "LoginUsername").sendKeys(username);
	    }

	    public void enterPassword(String websiteName, String password) {
	        getElement(websiteName, "LoginPassword").sendKeys(password);
	    }

	    public void clickLogin(String websiteName) {
	        getElement(websiteName, "LoginButton").click();
	    }
	}

}
