package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import Automation.BDDFramework.Base;
import pageObjects.CountrySelectionPage;

public class stepDefinitionsCountrySelect extends Base{	
	// define all the required page object for various pages in one single place
	CountrySelectionPage countryselectionpage = new CountrySelectionPage(driver);
	
	 @And("^User selects country (.+)$")
	    public void user_selects_country(String country) throws Throwable {
		 	countryselectionpage.getCountrySelect().click();
	        Thread.sleep(waitTimer);
	        
			// take screen shot
			if (wantScreenShot) {
				takeSnapShot(driver, imgFile(imgPath));
			}        
	        
			countryselectionpage.setCountry(country).click();
	        Thread.sleep(waitTimer);
	        
			// take screen shot
			if (wantScreenShot) {
				takeSnapShot(driver, imgFile(imgPath));
			}        
	    }

	    @And("^User ticks Terms and Conditions$")
	    public void user_ticks_terms_and_conditions() throws Throwable {
	    	countryselectionpage.getCheckAgree().click();
	        Thread.sleep(waitTimer);
	        
			// take screen shot
			if (wantScreenShot) {
				takeSnapShot(driver, imgFile(imgPath));
			}        
	    }

	    @And("^User clicks Proceed button$")
	    public void user_clicks_proceed_button() throws Throwable {
	    	countryselectionpage.getProceedBtn().click();
	        Thread.sleep(waitTimer);
	        
			// take screen shot
			if (wantScreenShot) {
				takeSnapShot(driver, imgFile(imgPath));
			}        
	    }

}
