package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import objectRepository.Locators;
import utils.Base;

public class FilterPage extends Base {
	private WebDriver driver;
	private WebDriverWait wait;
	WebElement rating;

	public FilterPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	// --------------------filteration based on rating---------------

	public void rating() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Locate the 5-star rating and click it
		rating = driver.findElement(Locators.ratingH);
		rating.click();

	}
	public void validateRating() {

		String ratingName = driver.findElement(Locators.verifyrating).getText();
		boolean actResult;
		try {
			if (ratingName.equalsIgnoreCase("5 Star")) {
				actResult = true;
				System.out.println("Filtering is working.........");
			}

		} catch (Exception e) {
			// ---------------------------------Capture a screenshot on
			// failure-------------------
			Base.captureScreenshot("Hotels Not Filtered...");
			actResult = false;
			System.out.println("Hotels not Flitered.......");

			throw e;
		}
	}

	// -------------------------filteration for Flight---------------------
	public void filterFLights() {
		WebElement ByAirline = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.Byairline));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ByAirline);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", ByAirline);
	}

	public void filterFlightsName() {
		WebElement ByAirlineName = driver.findElement(Locators.FilterByFlightName);
		// ((JavascriptExecutor)
		// driver).executeScript("arguments[0].scrollIntoView(true);", ByAirlineName);
		// ((JavascriptExecutor) driver).executeScript("arguments[0].click();",
		// ByAirlineName);
		ByAirlineName.sendKeys(Keys.ENTER);
	}

	public void validateFlights() {

		String flightname = driver.findElement(Locators.flightcheck).getText();
		boolean actResult;
		try {
			if (flightname.equalsIgnoreCase("Air India")) {
				actResult = true;
				System.out.println("Filtering is working.........");
			}

		} catch (Exception e) {
			// ---------------------------------Capture a screenshot on
			// failure-------------------
			Base.captureScreenshot("Flights Not Filtered...");
			actResult = false;
			System.out.println("Flights not Flitered.......");

			throw e;
		}

	}

}
