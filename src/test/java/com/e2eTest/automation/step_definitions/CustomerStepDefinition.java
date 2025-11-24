package com.e2eTest.automation.step_definitions;

import com.e2eTest.automation.page_objects.CatalogPage;
import com.e2eTest.automation.page_objects.CustomerPage;
import com.e2eTest.automation.utils.ConfigFileReader;
import com.e2eTest.automation.utils.SelectFromListUtils;
import com.e2eTest.automation.utils.SeleniumUtils;
import com.e2eTest.automation.utils.Validations;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CustomerStepDefinition {

	private CatalogPage catalogPage;
	private SeleniumUtils seleniumUtils;
	private ConfigFileReader configFileReader;
	private Validations validations;
	private SelectFromListUtils selectFromListUtils;

	public CustomerStepDefinition() {
		seleniumUtils = new SeleniumUtils();
		configFileReader = new ConfigFileReader();
		catalogPage = new CatalogPage();
		validations = new Validations();
		selectFromListUtils = new SelectFromListUtils();

	}
	/* TC_01 chercher product */

	@When("Je clique la liste Customers")
	public void jeCliqueLaListeCustomers() {
		seleniumUtils.click(CustomerPage.getListCustomers());

	}

	@When("Je clique sur le bouton customers")
	public void jeCliqueSurLeBoutonCustomers() {
		seleniumUtils.click(CustomerPage.getBtnCustomers());
	}

	@When("Je saisis l email {string}")
	public void jeSaisisLEmail(String searchEmail) {
       seleniumUtils.writeText(CustomerPage.getSearchEmail(), "minyar.lamine2@gmail.com");
	}

	@When("Je saisis FirstName {string}")
	public void jeSaisisFirstName(String firstName) {
      seleniumUtils.writeText(CustomerPage.getSearchFName(), firstName);
	}

	@When("Je saisis LastName {string}")
	public void jeSaisisLastName(String lastName) {
     seleniumUtils.writeText(CustomerPage.getSearchLName(), lastName);
	}

	@When("Je selectionne date birthday Month")
	public void jeSelectionneDateBirthdayMonth() {
		selectFromListUtils.selectDropDownListByIndex(CustomerPage.getSearchMonthBirth(), 3);
	}

	@When("Je selectionne date birthday Day")
	public void jeSelectionneDateBirthdayDay() {
       selectFromListUtils.selectDropDownListByIndex(CustomerPage.getSearchDayBirth(), 12);
	}

	@When("Je selectionne date Debut enregistrement")
	public void jeSelectionneDateDebutEnregistrement() {

	}

	@When("Je selectionne date Fin enregistrement")
	public void jeSelectionneDateFinEnregistrement() {

	}

	@When("Je selectionne les options {string} et {string} dans Custompers roles")
	public void jeSelectionneLesOptionsEtDansCustompersRoles(String Administrators , String Guests) {
    
	}

	@Then("le customer affiche dans les resultats")
	public void leCustomerAfficheDansLesResultats() {

	}

}
