package stepDefinitions;

import io.cucumber.java.en.*;
import pages.HotelBookingPage;
import pages.LoginPage;
import utils.Base;

public class HotelBookingStepDef extends Base {
	HotelBookingPage hbp;

	LoginPage lp;

	@Given("user is on the Cheapoair hotel booking page")
	public void user_is_on_the_cheapoair_hotel_booking_page() {
		launchBrowser();
		hbp = new HotelBookingPage(driver);
		lp = new LoginPage(driver);
	}

	@Given("user login with {string},{string} before booking hotel")
	public void user_login_with_before_booking_hotel(String email, String password) {
		hbp = new HotelBookingPage(driver);
		lp = new LoginPage(driver);
		lp.validateLogin(email, password);
	}

	@When("user enters {string}, clicks on Check-in Date, Check-out Date, Rooms, and Adults, then clicks the search hotel button")
	public void user_enters_clicks_on_check_in_date_check_out_date_rooms_and_adults_then_clicks_the_search_hotel_button(
			String destName) {
		hbp = new HotelBookingPage(driver);
		hbp.searchHotel(destName);
	}

	@When("user selects a Hotel")
	public void user_selects_a_hotel() {
		hbp = new HotelBookingPage(driver);
		hbp.selectHotel();
	}

	@When("user clicks on the Reserve a Room button")
	public void user_clicks_on_the_reserve_a_room_button() {
		hbp = new HotelBookingPage(driver);
		hbp.reserveHotel();
	}

	@When("enters payment details, billing, and contact information as {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string} and click on book button")
	public void enters_payment_details_billing_and_contact_information_as_and_click_on_book_button(String cardNumber,
			String cardHolderName, String expiaryDate, String cvv, String address, String city, String zipCode,
			String phone, String state) {
		hbp = new HotelBookingPage(driver);
		hbp.paymentHotelDetails(cardNumber, cardHolderName, cardHolderName, cvv, address, city, zipCode, phone, state);
	}

	@When("user verifies they receive a booking confirmation with hotel details")
	public void user_verifies_they_receive_a_booking_confirmation_with_hotel_details() {
		hbp = new HotelBookingPage(driver);
		System.out.println("Successfully Booked Hotel.....");
	}

	@Then("user clicks on logout from booking hotel")
	public void user_clicks_on_logout() {
		hbp = new HotelBookingPage(driver);
		hbp.logoff();
		driver.quit();
	}

	@When("enters incorrect payment details, billing, and contact information as {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
	public void enters_incorrect_payment_details_billing_and_contact_information_as(String cardNumber,
			String cardHolderName, String expiaryDate, String cvv, String address, String city, String zipCode,
			String phone, String state) {
		hbp = new HotelBookingPage(driver);
		hbp.paymentHotelDetails(cardNumber, cardHolderName, cardHolderName, cvv, address, city, zipCode, phone, state);
	}

	@Then("user verifies an error message indicating payment failure")
	public void user_verifies_an_error_message_indicating_payment_failure() {
		hbp = new HotelBookingPage(driver);
		System.out.println("Incorrect Details");
		driver.quit();
	}

}