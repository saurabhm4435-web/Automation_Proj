package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;



@RunWith(Cucumber.class)
@CucumberOptions(
		features= ".\\src\\test\\resources\\Feature",
		glue="stepDefinitions",
		plugin = {"pretty","html:report/HTMLReports.html",
				"json:report/json_report.json",
				"junit:report/junit_report.xml"
		}
		
		)
public class TestRunner {

}
