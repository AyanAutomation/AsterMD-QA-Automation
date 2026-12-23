package Runner_Cucumber;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// Runs every feature in Feature/Vrio_Enviorement_setup (one feature per TestNG method), in alphabetical order like a TestNG class run without an XML.
@CucumberOptions(features = "src/test/resources/Cucumber/Feature/Vrio_Enviorement_setup", glue = "Cucumber.Step.Definition.Java.Classes", monochrome = true, plugin = {"pretty", "html:target/cucumber-Vrio_Enviorement_setup.html"})
public class Vrio_Enviorement_setup_Runner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {

		return super.scenarios();
	}
}
