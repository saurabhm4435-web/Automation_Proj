package objectRepository;

import org.openqa.selenium.By;

public class Locators {
//---------------------Web element for account creation---------------
	public static By SignJoin = By.xpath("//span[@class='text']");
	public static By Email = By.xpath("//*[@id=\"modal\"]/div/div/div/div/div/div[2]/div[2]/div[3]/div[1]/input");
	public static By ClickToNext = By.xpath("//button[contains(text(), 'Next')]");
	public static By FirstName = By.xpath("//input[contains(@name,'firstName')]");
	public static By LastName = By.xpath("//input[contains(@name,'lastName')]");
	public static By CreatePassword = By.xpath("//input[@name='password']");
	public static By ClickToJoinForFree = By.xpath("//button[contains(text(), 'Join for free')]");
	public static By BookYourTrip = By.xpath("//a[@title=\"Book your trip now\"]");

//--------------------- Web element for login-------------------------------
	public static By clickSigninButton = By.xpath("//span[text()='Sign In']");
	public static By emailAddress = By
			.xpath("//*[@id=\"modal\"]/div/div/div/div/div/div[2]/div[2]/div[3]/div[1]/input");
	public static By password = By.xpath("//input[contains(@name,'password')]");
	public static By popupclose = By.xpath("//div[text()='Welcome back!']");
	public static By redirect = By.xpath("//*[@id=\"modal\"]/div/div/div/div/div/div[2]/div[2]/div[3]/a");
	public static By forgotPassword = By.xpath("//a[contains(text(),'Forgot')]");
	public static By loginButton = By.xpath("//button[contains(text(),'Sign In')]");

//---------------------------- Web element for flight booking---------------------
	// Web element for flight booking
	public static By onewayTrip = By.xpath("//*[@id=\"panel-1\"]/div/div[3]/div[1]/fieldset/div[2]/label");
	public static By source = By.xpath("//input[@id=\"from0\"]");
	public static By Destination = By.xpath("//*[@id=\"to0\"]");
	public static By DepartDateButton = By.xpath("//*[@id=\"cal0\"]");
	public static By Departdate = By.xpath("//*[@id=\"widgetcalendar\"]/div[1]/div[1]/div[3]/div[31]/a");
	public static By SearchFlights = By.xpath("//*[@id=\"searchNow\"]");
	public static By SelectFlight = By.xpath("//*[@id=\"contIndex__3\"]/section/div/div[3]/div/button");
	public static By EmailAddress = By.xpath("(//input[@name = 'travelers[0].Email'])");
	public static By FirstNameFlight = By.xpath("(//input[@name = 'travelers[0].FirstName'])");
	public static By MiddleName = By.xpath("(//input[@name = 'travelers[0].MiddleName'])");
	public static By LastNameFlight = By.xpath("(//input[@name = 'travelers[0].LastName'])");
	public static By Month = By.xpath("(//select[@name = 'travelers[0].Month'])");
	public static By MonthValue = By.xpath(
			"//*[@id=\"paxForm\"]/div/article/div[2]/section/div[2]/div[1]/div/div/div/div[1]/div[1]/select/option[6]");
	public static By DateOfBirth = By.xpath("//input[@name = 'travelers[0].Day']");
	public static By YearOfBirth = By.xpath("//input[@name = 'travelers[0].Year']");
	public static By MaleGender = By.xpath("//label[@for= 'travelers[0].Gender.Male']");
	public static By FemaleGender = By.xpath("//label[@for= 'travelers[0].Gender.Female']");
	public static By PassportNumber = By.xpath("//input[@name= 'travelers[0].PassportDetails.Number']");
	public static By IssuingMonth = By.name("travelers[0].PassportDetails.Month");
	public static By SelectIssuingMonth = By.xpath(
			"//*[@id=\"paxForm\"]/div/article/div[2]/section/div[3]/div[2]/div[1]/div[2]/div[1]/div[1]/select/option[3]");
	public static By IssuingDate = By.xpath("(//input[@name= 'travelers[0].PassportDetails.Day'])[1]");
	public static By IssuingYear = By.xpath("(//input[@name= 'travelers[0].PassportDetails.Year'])[1]");
	public static By ExpiryMonth = By.xpath("(//select[@name= 'travelers[0].PassportDetails.Month'])[2]");
	public static By ExpiryDate = By.xpath("(//input[@name= 'travelers[0].PassportDetails.Day'])[2]");
	public static By ExpiryYear = By.xpath("(//input[@name= 'travelers[0].PassportDetails.Year'])[2]");
	public static By IssuingCountry = By.xpath("//select[@name= 'travelers[0].PassportDetails.IssueCountry']");
	public static By CheckoutFlight = By.xpath("//button[@id= 'focus-button']");
	public static By CardNumber = By.xpath("(//input[@name= 'cardsInfo[0].cardNumber'])");
	public static By NameOnCard = By.xpath("(//input[@name= 'cardsInfo[0].accountHolder'])");
	public static By ExpiryDateCard = By.xpath("(//input[@name= 'cardsInfo[0].expiryDate'])");
	public static By CVV = By.xpath("(//input[@name= 'cardsInfo[0].cvvNumber'])");
	public static By CountryBilling = By.xpath("//select[@name= 'billingInfo.country']");
	public static By AddressBilling = By.xpath("//input[@name= 'billingInfo.address1']");
	public static By Zip = By.xpath("//input[@name= 'billingInfo.postalCode']");
	public static By City = By.xpath("//input[@name= 'billingInfo.city']");
	public static By State = By.xpath("//input[@name= 'stateInput']");
	public static By ContactPhone = By.xpath("//input[@name= 'billingInfo.billingPhone']");
	public static By confirmEmailAddress = By.xpath("//input[@name= 'billingInfo.email']");
	public static By Airlines = By.xpath("//input[@aria-label='Air India true 243.98']");

//-------------------------- Web element for Hotel Booking Page------------------------
	// -------------------------- Web element for Hotel Booking
	// Page------------------------
	public static By Hotels = By.xpath("//a[@id='hotels']");
	public static By DestinationHotel = By.xpath("//input[@id='from']");
	public static By CalendarHotel1 = By.xpath("(//div[@class='widget__input is-active'])[1]");
	public static By CheckinDate = By.xpath("//a[@aria-label='15 February 2025']");
	public static By CalendarHotel2 = By.xpath("//input[@id='cal1']");
	public static By Checkout = By.xpath("//a[@aria-label='20 February 2025']");
	public static By Room = By.xpath("//div[text()=\"1\"]");
	public static By SearchHotels = By.id("hotelSearchBtn");
	public static By SelectHotels = By.xpath("(//button[@data-test=\"selectButton\"])[1]");
	public static By selectImg = By
			.xpath("//*[@id=\"SelectRoomsSection\"]/div[2]/div[1]/div/div[1]/div/div[1]/div/img");
	public static By Reserve = By.xpath("(//button[text()=\"Reserve\"])[1]");
	// Guest Details
	public static By guestText = By.xpath("//h3[text()=\"Guest Details\"]");
	public static By firstNameHotels = By.xpath("//input[@placeholder=\"First Name*\"]");
	public static By lastNameHotels = By.xpath("//input[@placeholder=\"Last Name*\"]");
	public static By CardText = By.xpath("//label[text()=\"Credit or Debit Card\"]");
	public static By cardNumberHotel = By.xpath("//input[@placeholder=\"Card Number *\"]");
	public static By cardHolderHotel = By.xpath("//input[@placeholder=\"Name on Card*\"]");
	public static By ExpiryDateHotel = By.xpath("//input[@name=\"cardsInfo[0].expiryDate\"]");
	public static By CvvHotel = By.xpath("//input[@name=\"cardsInfo[0].cvvNumber\"]");
	public static By bill = By.xpath("//header[text()=\"Billing & Contact Information\"]");
	public static By CountryForHotel = By.xpath("//select[@name=\"billingInfo.country\"]");
	public static By SelectCountryForHotel = By.xpath("//option[text()=\"India\"]");
	public static By PayButton = By.xpath("(//span[text()=\"USD\"])[1]");

//---------------------- web element for filterating Hotel----------------
	// Web element for By Airlines

//-------------------WebElement for logOff----------------------------

//	public static By backArrow = By.xpath("//*[@id=\"app\"]/div/div/span"); // For flight
//	// Logoff
//	public static By CheapOairText = By.xpath("//*[@id=\"PageHeader\"]/div[2]/div/a");
//	public static By userNameIcon = By.xpath("//span[@class='name-loyalty-wrapper']");
//	public static By signoutButton = By.xpath("//*[@id=\"user-detail-menu\"]/div[3]/ul/li[7]");
//		public static By Byairline = By.xpath("//span[@aria-label=\"By Airline\"]");
	// web element for flight Name filteration
//	public static By FilterByFlightName = By.xpath("//*[@id=\"filter\"]/section[6]/div/div/div[1]/ul/li[1]/input");

	public static By backArrow = By.xpath("//*[@id=\"app\"]/div/div/span"); // For flight
	public static By CheapOairText = By.xpath("//*[@id=\"PageHeader\"]/div[2]/div/a");
	public static By userNameIcon = By.xpath("//span[@class='name-loyalty-wrapper']");
	public static By signoutButton = By.xpath("//*[@id=\"user-detail-menu\"]/div[3]/ul/li[7]");

	// ---------------------- web element for filterating Hotel----------------
	// Web element for By Airlines
	public static By Byairline = By.xpath("//span[@aria-label=\"By Airline\"]");
	public static By flightcheck = By.xpath("(//span[text()='Air India'])[6]");
	// web element for flight Name filteration
	public static By FilterByFlightName = By.xpath("//*[@id=\"filter\"]/section[6]/div/div/div[1]/ul/li[1]/input");
	// ------------------------webElement for Hotel Filteration--------------------
	public static By ratingH = By.xpath("(//input[@value='5'])[1]");
	public static By verifyrating = By.xpath("//span[text()='5 Star']");
	public static By gymH = By.xpath("//input[@value='Gym']");

}
