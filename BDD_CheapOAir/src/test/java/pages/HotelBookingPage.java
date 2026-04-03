package pages;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.Base;
import objectRepository.Locators;

public class HotelBookingPage {
	private WebDriver driver;
	private WebDriverWait wait;

	public HotelBookingPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}

	public void searchHotel(String DestHotel) {
//-------------------------Click on Hotels-------------------------------------
		WebElement hotelclick = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.Hotels));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", hotelclick);
//		driver.findElement(Locators.Hotels).click();
//-------------------------Enter destination  hotel----------------------------------
		WebElement DesttHotel = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.DestinationHotel));
		DesttHotel.click();
//		DesttHotel.clear();
		DesttHotel.sendKeys(DestHotel);
		DesttHotel.sendKeys(Keys.ENTER);
//------------------------Make CalendarHotel1 clickable using JavaScript-----------------------
		WebElement calendar1 = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.CalendarHotel1));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", calendar1);

//-----------------------Select check-in and check-out dates and Search the Hotel----------------------

		driver.findElement(Locators.CheckinDate).click();
		driver.findElement(Locators.CalendarHotel2).click();
		driver.findElement(Locators.Checkout).click();
		driver.findElement(Locators.SearchHotels).click();

	}

	public void selectHotel() {
//------------------------Select Hotel-------------------------------
		WebElement shh = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.SelectHotels));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", shh);

	}

	public void reserveHotel() {
// -------------------Store the current window handle-------------------------
		String mainWindowHandle = driver.getWindowHandle();
//--------------------- Wait for the new tab to appear----------------------
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
//---------------------------Get all window handles-------------------------
		Set<String> allWindowHandles = driver.getWindowHandles();
		for (String windowHandle : allWindowHandles) {
			if (!windowHandle.equals(mainWindowHandle)) {
				// Switch to new tab
				driver.switchTo().window(windowHandle);
				break;
			}
		}
//--------------------------waiting for Hotel IMG to pe present-------------------------
		WebElement img = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.selectImg));
//---------------- Scroll to the element--------------------------
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", img);
//------------------------click reserve------------------------
		driver.findElement(Locators.Reserve).click();

	}

	public boolean paymentHotelDetails(String cardNum, String HolderName, String exName, String CvvNum,
			String addressHotel, String cityHotel, String zipCodeHotel, String phoneHotel, String StateHotel) {

		boolean HotelResult;
		try {

//------------------- Fill in booking details-----------------------------
			WebElement guestHotel = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.guestText));
//------------------- Scroll to the element-----------------------------
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", guestHotel);

//-----------------waiting for card text--------------------------------------------------
			WebElement cart = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.CardText));
//----------------------Scroll to the element-------------------------
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cart);
//-----------------card No-------------------------------
			WebElement cardNo = driver.findElement(Locators.cardNumberHotel);
			Assert.assertTrue(cardNo.isDisplayed(), "Card Number field is not visible");
			cardNo.click();
			cardNo.sendKeys(cardNum);
			cardNo.sendKeys(Keys.ENTER);
//-------------------cardHotel----------------------------			
			WebElement cardHotel = driver.findElement(Locators.cardHolderHotel);
			Assert.assertTrue(cardHotel.isDisplayed(), "Card Holder Name field is not visible");
			cardHotel.click();
			cardHotel.sendKeys(HolderName);
			cardHotel.sendKeys(Keys.ENTER);
//---------------------Expiary date--------------------
			WebElement Expiary = driver.findElement(Locators.ExpiryDateHotel);
			Assert.assertTrue(Expiary.isDisplayed(), "Expiry Date field is not visible");
			Expiary.click();
			Expiary.sendKeys(exName);
			Expiary.sendKeys(Keys.ENTER);
//--------------------------cvv----------------------------			
			WebElement cvvH = driver.findElement(Locators.CvvHotel);
			Assert.assertTrue(cvvH.isDisplayed(), "CVV field is not visible");
			cvvH.click();
			cvvH.sendKeys(CvvNum);
			cvvH.sendKeys(Keys.ENTER);
//-----------waiting for billing info to appear------------------------
			WebElement bill1 = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.bill));
//---------------------------Scroll to the element----------------------------
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bill1);
//------------------select the country------------------------------			
			WebElement selectv = driver.findElement(Locators.CountryForHotel);
			Select select = new Select(selectv);
			select.selectByVisibleText("India");
// --------------------------Address-----------------------------------
			WebElement address = driver.findElement(Locators.AddressBilling);
			address.click();
			address.sendKeys(addressHotel);
// ---------------------------Zip Code-----------------------------------
			WebElement zip = driver.findElement(Locators.Zip);
			zip.click();
			zip.sendKeys(zipCodeHotel);
// --------------------------City-----------------------------------
			WebElement city = driver.findElement(Locators.City);
			city.click();
			city.sendKeys(cityHotel);
// ---------------------------State----------------------------------
			WebElement state = driver.findElement(Locators.State);
			state.click();
			state.sendKeys(StateHotel);
// ---------------------------Contact-----------------------------------
			WebElement contactphone = driver.findElement(Locators.ContactPhone);
			contactphone.click();
			contactphone.sendKeys(phoneHotel);
//--------------pay Button----------------------------------
			driver.findElement(Locators.PayButton).click();
			HotelResult = true;
		} catch (Exception e) {
			// ---------------------------------Capture a screenshot on
			// failure-------------------
			Base.captureScreenshot("HotelBooking_Failure");
			HotelResult = false;
			System.out.println("************Invalid Payment Detail in Hotel Booking: " + HotelResult);

			throw e;
		}
		System.out.println("************Hotel is Succesfully Booked " + HotelResult);
		return HotelResult;

	}

//----------------------------logoff-------------------------------------
	public void logoff() {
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
