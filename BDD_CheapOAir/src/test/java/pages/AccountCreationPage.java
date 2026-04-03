package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import objectRepository.Locators;
import utils.Base;

//import utils.Base;
public class AccountCreationPage {
	private WebDriver driver;
	private WebDriverWait wait;

	public AccountCreationPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public boolean validateAccountCreation(String emailId, String firstName, String lastName, String creationPassword) {
		
		
		WebElement SignInIcon = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.SignJoin));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", SignInIcon);
		boolean actResult;
		try {
//			driver.findElement(Locators.SignJoin).click();
			WebElement email = driver.findElement(Locators.Email);
			email.click();
			email.sendKeys(emailId);
			email.sendKeys(Keys.ENTER);
			driver.findElement(Locators.ClickToNext).click();
			WebElement firstName_ = driver.findElement(Locators.FirstName);
			firstName_.click();
			firstName_.sendKeys(firstName);
			WebElement lastName_ = driver.findElement(Locators.LastName);
			lastName_.click();
			lastName_.sendKeys(lastName);
			WebElement createPassword_ = driver.findElement(Locators.CreatePassword);
			createPassword_.click();
			createPassword_.sendKeys(creationPassword);
			driver.findElement(Locators.ClickToJoinForFree).click();
			WebElement BookYourTripButton = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.BookYourTrip));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", BookYourTripButton);
			WebElement UsernameIconbutton = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.userNameIcon));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", UsernameIconbutton);
//			driver.findElement(Locators.userNameIcon).click();
			driver.findElement(Locators.signoutButton).click();
			actResult = true;
		} catch (Exception e) {
			// ---------------------------------Capture a screenshot on
			// failure-------------------
			Base.captureScreenshot("AccountCreation_Failure");
			actResult = false;
			System.out.println("************Actual Result of Account Creation Page: " + actResult);
			driver.quit();
			throw e;
		}
		System.out.println("************Actual Result of Account Creation Page: " + actResult);
		return actResult;
	}
}
