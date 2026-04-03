package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Base {

	public static WebDriver driver;
	public static final int WAITTIME = 1000;

	public void launchBrowser() {

		Properties prop = PropertyReader.readProperties();

		if (prop.getProperty("Browser").equalsIgnoreCase("Chrome"))
			driver = new ChromeDriver();
		else if (prop.getProperty("Browser").equalsIgnoreCase("Firefox"))
			driver = new FirefoxDriver();
		else if (prop.getProperty("Browser").equalsIgnoreCase("Edge"))
			driver = new EdgeDriver();

		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(120));

		// Opening URL

		driver.get(prop.getProperty("Url"));

	}

	public static void sleep(int WAITTIME) {
		try {
			Thread.sleep(WAITTIME);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void captureScreenshot(String errorMessage) {

		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy_HH_mm_ss"); // yyyy-MM-dd
		String dateTime = sdf.format(date); // 27-01-2025_16_43_54
		String fileName = errorMessage + "_" + dateTime + ".png";
		TakesScreenshot scrShot = (TakesScreenshot) driver;
		File srcFile = scrShot.getScreenshotAs(OutputType.FILE);
		File destFile = new File(".\\Screenshot\\" + fileName);

		try {
			FileUtils.copyFile(srcFile, destFile);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
