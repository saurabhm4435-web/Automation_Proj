package stepDefinitions;

import io.cucumber.java.en.*;
import pages.FilterPage;
import pages.FlightBookingPage;
import pages.HotelBookingPage;
import pages.LoginPage;
import utils.Base;

public class FilterPageStepDef extends Base{
	
	LoginPage lp;
	FlightBookingPage fbp;
	HotelBookingPage hbp;
	FilterPage fp;
	
	@Given("user is on the Cheapoair flight booking page for filtering")
	public void user_is_on_the_cheapoair_flight_booking_page_for_filtering() {
		launchBrowser();
		fp = new FilterPage(driver);
	}
	
	@Given("user login with {string},{string} before filtering")
	public void user_login_with(String email, String password) {
		lp = new LoginPage(driver);
		fp = new FilterPage(driver);
		lp.validateLogin(email, password);
	}
	@When("the user selects the one way mode trip option before filtering")
	public void the_user_selects_the_one_way_mode_trip_option() {
		fp = new FilterPage(driver);
	    fbp = new FlightBookingPage(driver);
		fbp.oneWayTrip();
	}

	@When("enters the {string} ,{string},Select DepartureDate,NoOfAdult and click search flight button")
	public void enters_the_select_departure_date_no_of_adult_and_click_search_flight_button(String depart, String destination) {
	    fbp = new FlightBookingPage(driver);
		fp = new FilterPage(driver);
	    fbp.flightDetails(depart, destination);
	}

	@When("user select Flight Airlines from filter")
	public void user_select_flight_airlines_from_filter() {
		fp = new FilterPage(driver);
	    fp.filterFLights();
	    fp.filterFlightsName();
	}

	@Then("user verifies only flights operated by selected Airline should be displayed")
	public void user_verifies_only_flights_operated_by_selected_airline_should_be_displayed() {
		fp = new FilterPage(driver);
		fp.validateFlights();
		driver.quit();
	}

	@Given("user is on the Cheapoair hotel booking page for filtering")
	public void user_is_on_the_cheapoair_hotel_booking_page_for_filtering() {
		launchBrowser();
		fp = new FilterPage(driver);
	    hbp = new HotelBookingPage(driver);
	}

	@When("user enters {string}, select CheckinInDate,CheckOutDate,Rooms,Adults and click search hotel button")
	public void user_enters_select_checkin_in_date_check_out_date_rooms_adults_and_click_search_hotel_button(String destination) {
	    hbp = new HotelBookingPage(driver);
	    hbp.searchHotel(destination);
	}

	@When("user selects Star Rating")
	public void user_selects_star_rating() {
		fp = new FilterPage(driver);
	    hbp = new HotelBookingPage(driver);
	    fp.rating();
	}

	@Then("user verifies only hotels with selected Star Rating should be displayed")
	public void user_verifies_only_hotels_with_selected_star_rating_should_be_displayed() {
		fp = new FilterPage(driver);
	    hbp = new HotelBookingPage(driver);

	    fp.validateRating();
	    driver.quit();
	}


}
