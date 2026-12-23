package Runner_Cucumber;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// Runs every feature in Feature/Channels_Module (one feature per TestNG method), in alphabetical order like a TestNG class run without an XML.
@CucumberOptions(features = "src/test/resources/Cucumber/Feature/Channels_Module", glue = "Cucumber.Step.Definition.Java.Classes", monochrome = true, plugin = {"pretty", "html:target/cucumber-Channels_Module.html"})
public class Channels_Module_Runner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {

		return super.scenarios();
	}
}
