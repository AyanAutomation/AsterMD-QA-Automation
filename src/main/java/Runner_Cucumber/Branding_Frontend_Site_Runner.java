package Runner_Cucumber;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// Runs every feature in Feature/Branding_Frontend_Site (one feature per TestNG method), in alphabetical order like a TestNG class run without an XML.
@CucumberOptions(features = "src/test/resources/Cucumber/Feature/Branding_Frontend_Site", glue = "Cucumber.Step.Definition.Java.Classes", monochrome = true, plugin = {"pretty", "html:target/cucumber-Branding_Frontend_Site.html"})
public class Branding_Frontend_Site_Runner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {

		return super.scenarios();
	}
}
