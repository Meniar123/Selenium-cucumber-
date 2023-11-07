package com.e2eTest.automation.step_definitions;

import com.e2eTest.automation.page_objects.AuthentificationPage;
import com.e2eTest.automation.utils.ConfigFileReader;
import com.e2eTest.automation.utils.SeleniumUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AuthentificationStepDefinition {

	private AuthentificationPage authentificationPage;
	private SeleniumUtils seleniumUtils;
	private ConfigFileReader configFileReader;
	
	public AuthentificationStepDefinition() {
		seleniumUtils = new SeleniumUtils();
		authentificationPage = new AuthentificationPage();
		configFileReader = new ConfigFileReader();
	}

	@Given("je me connecte sur l application nopecommerce")
	public void jeMeConnecteSurLApplicationNopecommerce() {
		seleniumUtils.get(configFileReader.getProperties("home.recette"));

	}

	@When("je saisis l mail {string}")
	public void jeSaisisLMail(String email) {
		seleniumUtils.writeText(AuthentificationPage.getEmail(), email);

	}

	@When("je saisis le password {string}")
	public void jeSaisisLePassword(String password) {
		seleniumUtils.writeText(AuthentificationPage.getPassword(), password);

	}

	@When("je clique sur le bouton login")
	public void jeCliqueSurLeBoutonLogin() {
		seleniumUtils.click(AuthentificationPage.getbtnLogin());

	}

	@Then("je me redirige vers la page home")
	public void jeMeRedirigeVersLaPageHome() {

	}
	
  /* TC_02*/
}
