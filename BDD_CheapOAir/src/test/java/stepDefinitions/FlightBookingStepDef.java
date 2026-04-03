package stepDefinitions;

import io.cucumber.java.en.*;
import pages.FlightBookingPage;
import pages.LoginPage;
import utils.Base;

public class FlightBookingStepDef extends Base {
	FlightBookingPage fbp;
	LoginPage lp;


	@Given("user is on the Cheapoair flight booking page")
	public void user_is_on_the_cheapoair_flight_booking_page() {
		launchBrowser();
		fbp = new FlightBookingPage(driver);
		lp = new LoginPage(driver);
	}

	@Given("user login with {string},{string} before booking flight")
	public void user_login_with(String email, String password) {
		lp = new LoginPage(driver);
		fbp = new FlightBookingPage(driver);
		lp.validateLogin(email, password);
	}

	@When("the user selects the one way mode trip option before booking flight")
	public void the_user_selects_the_one_way_mode_trip_option() {
		fbp = new FlightBookingPage(driver);
		fbp.oneWayTrip();
	}

	@When("enters the {string} ,{string},Select DepartureDate, NoOfAdult and click search flight button")
	public void enters_the_select_departure_date_no_of_adult_and_click_search_flight_button(String departure,
			String destination) {
		fbp = new FlightBookingPage(driver);
		fbp.flightDetails(departure, destination);
	}

	@Then("user verifies list of available flights are displayed and selects the flight")
	public void user_verifies_list_of_available_flights_are_displayed_and_selects_the_flight() {
		fbp = new FlightBookingPage(driver);
		fbp.validateFlights();  //select flight
	}

	@Then("user enters valid traveler details middleName as {string},Dateofbirth as {string},yearofbirth as {string},Passportnumber as {string},IssuingDate as {string},IssuingYear as {string},ExpiryDate as {string},ExpiryYear as {string}, Country as {string}  and click on checout button")
	public void user_enters_valid_traveler_details_middle_name_as_dateofbirth_as_yearofbirth_as_passportnumber_as_issuing_date_as_issuing_year_as_expiry_date_as_expiry_year_as_country_as_and_click_on_checout_button(
			String middleName, String dateOfBirth, String yearOfBirth, String passportNumber, String issuingDate,
			String issuingYear, String expiryDate, String expiryYear, String country) {
		fbp = new FlightBookingPage(driver);
		fbp.validTravelDetails(middleName, dateOfBirth, yearOfBirth, passportNumber, issuingDate, issuingYear, expiryDate, expiryYear, country);
	}

	@Then("user enters payment information Cardnumber as {string},Cardname as {string},CardExpiryDate as {string},CVV as {string},CountryP as {string},Address as {string},Zip as {string},City as {string},State as {string},Phone as {string},Email as {string} and user confirms booking")
	public void user_enters_payment_information_cardnumber_as_cardname_as_card_expiry_date_as_cvv_as_country_p_as_address_as_zip_as_city_as_state_as_phone_as_email_as_and_user_confirms_booking(
			String cardNumber, String cardName, String cardExpiryDate, String cvv, String counrtyP, String adress,
			String zip, String city, String state, String phone, String email) {
		fbp = new FlightBookingPage(driver);
		fbp.validPaymentDetails(cardNumber, cardName, cardExpiryDate, cvv, counrtyP, adress, zip, city, state, phone,
				email);
	}

	@Then("user clicks on logout from booking flight")
	public void user_confirms_booking() {
		fbp = new FlightBookingPage(driver);
		fbp.logoff();
		driver.quit();
	}

	@Then("user verify error message indicating payment failure should be failure")
	public void user_verify_error_message_indicating_payment_failure_should_be_failure() {
		System.out.println("Invalid Payment details");
		driver.quit();
	}

}
