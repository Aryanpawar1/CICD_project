package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/java/cucumber",
	    glue = "Framework.StepDefinitions",
	    monochrome = true,
	    plugin = {"pretty"}
	)
	public class TestNGTestRunner extends AbstractTestNGCucumberTests {
	}