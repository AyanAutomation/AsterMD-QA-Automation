package Runner_Cucumber;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// Single storefront order only: runs Feature/Frontend_Store_Front/Product_Choose.feature.
@CucumberOptions(features = "src/test/resources/Cucumber/Feature/Frontend_Store_Front/Product_Choose.feature", glue = "Cucumber.Step.Definition.Java.Classes", monochrome = true, plugin = {"pretty", "html:target/cucumber-Product_Choose.html"})
public class Product_Choose_Runner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel = false)
	public Object[][] scenarios() {

		return super.scenarios();
	}
}
