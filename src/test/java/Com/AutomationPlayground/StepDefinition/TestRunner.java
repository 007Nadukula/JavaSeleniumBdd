package Com.AutomationPlayground.StepDefinition;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features", // Specify the path to your feature files
		glue = {"Com.AutomationPlayground.StepDefinition","AutomationPlayground.GenericUtility"} , // Specify the package where your step
																				// definitions are located
		tags = "@SomkeTest", // Specify the tags if you want to run only specific scenarios
		plugin = { "pretty", "html:target/cucumber-reports" },
// Specify the desired output formats
		monochrome = true, dryRun = false // 🔹 This enables dry run mode
)
public class TestRunner extends AbstractTestNGCucumberTests {
// This class will be empty
}