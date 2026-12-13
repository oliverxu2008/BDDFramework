package stepDefinitions;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import Automation.BDDFramework.Base;
import io.cucumber.java.Scenario;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends Base{

	
	@Before()
	public void beforevaldiation()
	{
		// System.out.println("Before Mobile  hook");
	}
	
	@After("@SmokeTest")
	public void afterValidation()
	{
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
		
	}

