package Runner_Cucumber;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// Runs every feature in Feature/Patient_Module (one feature per TestNG method), in alphabetical order like a TestNG class run without an XML.
@CucumberOptions(features = "src/test/resources/Cucumber/Feature/Patient_Module", glue = "Cucumber.Step.Definition.Java.Classes", monochrome = true, plugin = {"pretty", "html:target/cucumber-Patient_Module.html"})
public class Patient_Module_Runner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {

		return super.scenarios();
	}
}
