package runner;

import E_Commerce.E2E_ECommerce.TestBase;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/java/features",
		glue = "steps",
		plugin = {"pretty", "html:target/cucumber-reports.html", "json:target/cucumber.json"}
		)
public class TestRunner extends TestBase {

	
}


