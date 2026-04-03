package stepDefinitions;

import io.cucumber.java.en.*;
import pages.AccountCreationPage;
import pages.LoginPage;
import utils.Base;

public class LoginStepDef extends Base {
	LoginPage lp = new LoginPage(driver);

	@Given("user is on the Cheapoair login page")
	public void user_is_on_the_cheapoair_login_page() {
		launchBrowser();
		lp = new LoginPage(driver);
	}

	@When("user enters valid email as {string} and password as {string} and click on the sign in button #data table")
	public void user_enters_valid_email_as_and_password_as_and_click_on_the_sign_in_button_data_table(String email,
			String password) {
		lp.validateLogin(email, password);
	}

	@Then("user validates home page")
	public void user_validates_home_page() {
		lp.validateLoginPage();
		driver.quit();
	}

	@Then("user verifies an error message indicating invalid credentials")
	public void user_verifies_an_error_message_indicating_invalid_credentials() {
		System.out.println("Invalid Details");
		driver.quit();
	}

}
