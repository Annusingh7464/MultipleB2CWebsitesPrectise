package utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class ReuseableMethods 
{

	public static final  int implicitlyWaitTime = 10 ;
	
	public static void implicitlyWaitTime(WebDriver driver)
	{
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitlyWaitTime));
	}
	
}
