package stepDefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.AccountCreationPage;
import utils.Base;

public class AccountCreationStepDef extends Base {
	AccountCreationPage acp;


	@Given("the user is on the account registration page")
	public void the_user_is_on_the_account_registration_page() {
		launchBrowser();
		acp = new AccountCreationPage(driver);
	}

	@When("the user enters Email as {string} , FirstName as {string}, LastName as {string}, Password as {string} and clicks on the join for free button")
	public void the_user_enters_email_as_first_name_as_last_name_as_password_as_and_clicks_on_the_join_for_free_button(
			String email, String firstName, String lastName, String password) {
		acp = new AccountCreationPage(driver);
		acp.validateAccountCreation(email, firstName, lastName, password);
	}

	@Then("user verifies the account is created")
	public void user_verifies_the_account_is_created() {
		System.out.println("Successfully Created Details");
		driver.quit();
	}

	@Then("user verifies an error message should be displayed on password field")
	public void user_verifies_an_error_message_should_be_displayed_on_password_field() {
		System.out.println("Invalid Details");
		driver.quit(); // Ensuring browser is closed
	}
}
