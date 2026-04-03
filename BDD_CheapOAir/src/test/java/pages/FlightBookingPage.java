package pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import objectRepository.Locators;
import utils.Base;

public class FlightBookingPage {
	private WebDriver driver;
	private WebDriverWait wait;

	public FlightBookingPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	}

	public void oneWayTrip() {
		WebElement onewayTrip = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.onewayTrip));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", onewayTrip);
	}

	public void flightDetails(String departureCity, String destination) {

		// ----------------------------Source-----------------------------------
		driver.findElement(By.xpath("//*[@id=\"panel-1\"]/div/div[4]/div/div[1]/div/div[1]/div[1]/a")).click();
		WebElement sourceName = driver.findElement(Locators.source);

		sourceName.sendKeys(departureCity);
		sourceName.sendKeys(Keys.ENTER);
		// ----------------------------Destination-----------------------------------
		driver.findElement(By.xpath("//*[@id=\"panel-1\"]/div/div[4]/div/div[1]/div/div[2]/div/a")).click();
		WebElement destinationName = driver.findElement(Locators.Destination);
		destinationName.sendKeys(destination);
		destinationName.sendKeys(Keys.ENTER);

		// ----------------------------DepartDate-----------------------------------
		driver.findElement(Locators.DepartDateButton).click();
		driver.findElement(Locators.Departdate).click();

		// ----------------------------Search Button-----------------------------------
		driver.findElement(Locators.SearchFlights).click();

	}

	public void validateFlights() {
		WebElement selectFlight = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.SelectFlight));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectFlight);
	}

	// String email, String firstName, String lastName,
	public void validTravelDetails(String middleName, String dateofbirth, String yearofbirth, String passportnumber,
			String issuingDate, String issuingYear, String expiryDate, String expiryYear, String Country) {

		// ----------------------------Email Address-----------------------------------
//				WebElement emailAddress = driver.findElement(Locators.EmailAddress);
//				emailAddress.click();
//				emailAddress.sendKeys(email);

		// ----------------------------First Name-----------------------------------
//				WebElement firstname = driver.findElement(Locators.FirstNameFlight);
//				firstname.click();
//				firstname.sendKeys(firstName);

		// ----------------------------Middle Name-----------------------------------
		WebElement middlename = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.MiddleName));
		middlename.click();
		middlename.sendKeys(middleName);

		// ----------------------------Last Name-----------------------------------
//				WebElement lastname = driver.findElement(Locators.LastNameFlight);
//				lastname.click();
//				lastname.sendKeys(lastName);

		// ----------------------------month-----------------------------------
		WebElement monthofBirth = driver.findElement(Locators.Month);
		monthofBirth.click();
		driver.findElement(Locators.MonthValue).click();

		// ----------------------------Date-----------------------------------
		WebElement dateofBirth = driver.findElement(Locators.DateOfBirth);
		dateofBirth.click();
		dateofBirth.sendKeys(dateofbirth);

		// ----------------------------Year of Birth-----------------------------------
		WebElement yearofDirth = driver.findElement(Locators.YearOfBirth);
		yearofDirth.click();
		yearofDirth.sendKeys(yearofbirth);

		// ----------------------------Gender-----------------------------------
		driver.findElement(Locators.MaleGender).click();

//				driver.findElement(Locators.FemaleGender).click();

		// ----------------------------Passport
		// Number-----------------------------------
		WebElement passport = driver.findElement(Locators.PassportNumber);
		passport.click();
		passport.sendKeys(passportnumber);

		// ----------------------------Issuing Month-----------------------------------
		WebElement issuingmonth = driver.findElement(Locators.IssuingMonth);
		issuingmonth.click();
		driver.findElement(Locators.SelectIssuingMonth).click();

		// ----------------------------Issuing Date-----------------------------------
		WebElement issuingdate = driver.findElement(Locators.IssuingDate);
		issuingdate.click();
		issuingdate.sendKeys(issuingDate);

		// ----------------------------Issuing Year-----------------------------------
		WebElement issuingyear = driver.findElement(Locators.IssuingYear);
		issuingyear.click();
		issuingyear.sendKeys(issuingYear);

		// ----------------------------Expiry Month-----------------------------------
		WebElement expirymonth = driver.findElement(Locators.ExpiryMonth);
		expirymonth.click();
		Select select = new Select(expirymonth);
		select.selectByVisibleText("March");

		// ----------------------------Expiry Date-----------------------------------
		WebElement expirydate = driver.findElement(Locators.ExpiryDate);
		expirydate.click();
		expirydate.sendKeys(expiryDate);

		// ----------------------------Expiry Year-----------------------------------
		WebElement expiryyear = driver.findElement(Locators.ExpiryYear);
		expiryyear.click();
		expiryyear.sendKeys(expiryYear);

		// ----------------------------Issuing
		// Country-----------------------------------
		WebElement issueCountry = driver.findElement(Locators.IssuingCountry);
		issueCountry.click();
		issueCountry.sendKeys(Country);

		// ----------------------------Button-----------------------------------
		driver.findElement(Locators.CheckoutFlight).click();

	}

	public boolean validPaymentDetails(String Cardnumber, String Cardname, String CardExpiryDate, String CVV,
			String Country1, String Address, String Zip, String City, String State, String Phone, String email) {
		boolean FlightResult;
		try {
			// ----------------------------Card Number-----------------------------------

			WebElement CardNumber = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.CardNumber));
			CardNumber.click();
			CardNumber.sendKeys(Cardnumber);

			// ----------------------------Name on Card-----------------------------------
			WebElement NameonCard = driver.findElement(Locators.NameOnCard);
			NameonCard.click();
			NameonCard.sendKeys(Cardname);

			// ---------------------------Card Expiry Dte-----------------------------------
			WebElement Expirydate = driver.findElement(Locators.ExpiryDateCard);
			Expirydate.click();
			Expirydate.sendKeys(CardExpiryDate);

			// ---------------------------Card CVV-----------------------------------
			WebElement cvv = driver.findElement(Locators.CVV);
			cvv.click();
			cvv.sendKeys(CVV);

			// ---------------------------Card Expiry Dte-----------------------------------
			WebElement country = driver.findElement(Locators.CountryBilling);
			country.click();
			country.sendKeys(Country1);
			country.sendKeys(Keys.ENTER);

			// --------------------------Address-----------------------------------
			WebElement address = driver.findElement(Locators.AddressBilling);
			address.click();
			address.sendKeys(Address);

			// ---------------------------Zip Code-----------------------------------
			WebElement zip = driver.findElement(Locators.Zip);
			zip.click();
			zip.sendKeys(Zip);

			// --------------------------City-----------------------------------
			WebElement city = driver.findElement(Locators.City);
			city.click();
			city.sendKeys(City);

			// ---------------------------State----------------------------------
			WebElement state = driver.findElement(Locators.State);
			state.click();
			state.sendKeys(State);

			// ---------------------------Contact-----------------------------------
			WebElement contactphone = driver.findElement(Locators.ContactPhone);
			contactphone.click();
			contactphone.sendKeys(Phone);

			// ---------------------------Confirm Email
			// Address-----------------------------------
			WebElement confirmEmailAddress = driver.findElement(Locators.confirmEmailAddress);
			confirmEmailAddress.click();
			confirmEmailAddress.clear();
			confirmEmailAddress.sendKeys(email);
			FlightResult = true;
		} catch (Exception e) {
			// ---------------------------------Capture a screenshot on
			// failure-------------------
			Base.captureScreenshot("FlightBooking_Failure");
			FlightResult = false;
			System.out.println("************Invalid Payment Detail in Flight Booking: " + FlightResult);
			throw e;
		}
		System.out.println("************FLight is Succesfully Booked " + FlightResult);
		return FlightResult;
	}

	public void logoff() {
		driver.findElement(Locators.backArrow).click();
		driver.findElement(Locators.backArrow).click();
		driver.findElement(Locators.CheapOairText).click();
		String mainWindowHandle = driver.getWindowHandle();

		// Wait for the new tab to appear
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));

		// Get all window handles
		Set<String> allWindowHandles = driver.getWindowHandles();

		for (String windowHandle : allWindowHandles) {
			if (!windowHandle.equals(mainWindowHandle)) {
				// Switch to new tab
				driver.switchTo().window(windowHandle);
				break;
			}
		}
		driver.findElement(Locators.userNameIcon).click();
		driver.findElement(Locators.signoutButton).click();
	}

}
