package Cucumber.Step.Definition.Java.Classes;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import AsterMD.Project.AsterMD.Base;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.DataTableType;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_Cucumber {

	public static WebDriver d;
	public static String Target_url;

	@Before
	public void setup() throws IOException {

		Base Browser_Base = new Base(); // Same browser setup as the TestNG tests: Browser and url properties, Chrome options (no Chrome sign-in prompt after the Google login), headless, maximize.
		Browser_Base.setup();
		d = Browser_Base.d;
		Target_url = Browser_Base.Target_url;
		/* Earlier browser setup, replaced by Base.setup() above (23 Dec 2026):
		Data_Fetcher_Cucumber f = new Data_Fetcher_Cucumber();
		String Browser = System.getProperty("Browser");
		if (Browser == null || Browser.isBlank()) Browser = System.getProperty("Browsername");
		if (Browser == null || Browser.isBlank()) Browser = f.Data_Fetcher("Browser");
		String Url_Property = System.getProperty("url");
		if (Url_Property != null) {
			Target_url = Url_Property;
		} else {
			Target_url = f.Data_Fetcher("Url");
		}

		if (Browser.equalsIgnoreCase("Chrome")) {
			WebDriverManager.chromedriver().setup();
			d = new ChromeDriver();
		} else if (Browser.equalsIgnoreCase("Firefox")) {
			WebDriverManager.firefoxdriver().setup();
			d = new FirefoxDriver();
		} else {
			throw new IllegalArgumentException("Unsupported browser: " + Browser + ". Supported values are Chrome and Firefox.");
		}

		d.manage().window().maximize();
		*/
	}

	@DataTableType(replaceWithEmptyString = "[blank]") // A DataTable cell with [blank] becomes "" for the TestNG methods; Cucumber turns a truly empty cell into null.
	public String Blank_Cell(String Cell) {

		return Cell;
	}

	@After
	public void Kill() {
		if (d != null) {
			d.quit();
			d = null;
		}
	}
}
