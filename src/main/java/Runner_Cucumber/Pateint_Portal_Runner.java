package Runner_Cucumber;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// Runs every feature in Feature/Pateint_Portal (one feature per TestNG method), in alphabetical order like a TestNG class run without an XML.
@CucumberOptions(features = "src/test/resources/Cucumber/Feature/Pateint_Portal", glue = "Cucumber.Step.Definition.Java.Classes", monochrome = true, plugin = {"pretty", "html:target/cucumber-Pateint_Portal.html"})
public class Pateint_Portal_Runner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {

		return super.scenarios();
	}
}
