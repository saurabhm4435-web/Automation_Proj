package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;

import objectRepository.Locators;
import utils.Base;

public class LoginPage {

	private WebDriver driver;
	private WebDriverWait wait;

	public LoginPage(WebDriver driver) {

		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	}

	public boolean validateLogin(String uName, String pwd) {
		boolean actResult = true;

		driver.findElement(Locators.clickSigninButton).click();
		try {
			WebElement email = driver.findElement(Locators.emailAddress);
			email.click();
			email.sendKeys(uName);
			email.sendKeys(Keys.ENTER);
			email.sendKeys(Keys.ENTER);

			WebElement password = driver.findElement(Locators.password);
			password.click();
			password.sendKeys(pwd);
			password.sendKeys(Keys.ENTER);

			driver.findElement(Locators.loginButton).click();

			WebElement closeIcon = wait.until(ExpectedConditions.presenceOfElementLocated(Locators.redirect));
			((JavascriptExecutor)driver).executeScript("arguments[0].click();",closeIcon);
			actResult = true;

		} catch (Exception e) {
	// ---------------------------------Capture a screenshot on failure-------------------
			Base.captureScreenshot("Login_Failure");
			actResult = false;
			driver.quit();
			System.out.println("************Actual Result of Login  Page: " + actResult);

			throw e;
		}
		System.out.println("************Actual Result of Login  Page: " + actResult);
		return actResult;

	}
	public void validateLoginPage() {
		boolean actResult ;
		String hs = driver.findElement(Locators.Hotels).getText();
		try
		{
			if(hs.equalsIgnoreCase("hotels"))
			{
				actResult = true;
				System.out.println("Successfully Logine......");
			}
		}
			
			catch (Exception e) {
				// ---------------------------------Capture a screenshot on failure-------------------
						Base.captureScreenshot("Login_NotValidated");
						actResult = false;
						System.out.println("Login Not Validated");

						throw e;
					}
		
	}

}

