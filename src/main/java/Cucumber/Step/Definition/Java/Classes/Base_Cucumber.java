package Cucumber.Step.Definition.Java.Classes;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import AsterMD.Project.AsterMD.Base;
import Listerners.Report_Listen;
import Report.Reports;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.DataTableType;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_Cucumber {

	public static WebDriver d;
	public static String Target_url;
	static ExtentReports Cucumber_Report = new Reports().Get_reports(); // One Extent report (Report_folder/report.html) for the Cucumber run, from a TestNG runner or Eclipse's Run As > Cucumber.

	@Before
	public void Report_Start(Scenario Scenario_Details) {

		String Scenario_Name = Scenario_Details.getName();
		ExtentTest Scenario_Report = Cucumber_Report.createTest(Scenario_Name); // One Extent entry per scenario, named after the scenario.
		Report_Listen.log_report.set(Scenario_Report); // Report_Listen.log_print_in_report() reads this, so the log lines inside the TestNG methods land in this scenario's entry.

		System.out.println();
		System.out.println("================ CUCUMBER SCENARIO | " + Scenario_Name + " ================");
	}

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

	@After(order = 20000) // Higher order runs first: this runs before Kill(), while the browser is still open for the failure screenshot.
	public void Report_Finish(Scenario Scenario_Details) {

		String Scenario_Name = Scenario_Details.getName();
		ExtentTest Scenario_Report = Report_Listen.log_report.get();
		Boolean Scenario_Failed = Scenario_Details.isFailed();

		if(Scenario_Failed == true){

			System.out.println();
			System.out.println("Scenario : " + Scenario_Name);
			System.out.println("Result   : FAIL");

			try {

				TakesScreenshot Screenshot_Driver = (TakesScreenshot) d;
				String Failure_Screenshot = Screenshot_Driver.getScreenshotAs(OutputType.BASE64);
				Scenario_Report.addScreenCaptureFromBase64String(Failure_Screenshot, "Failure Screenshot - " + Scenario_Name);

			} catch(Exception e) {

				Scenario_Report.warning("⚠️ Screenshot capture failed. Reason: " + e.getMessage());
				System.out.println("⚠️ Screenshot capture failed. Reason: " + e.getMessage());
			}

			Scenario_Report.log(Status.FAIL, "Scenario failed: " + Scenario_Name);
		}
		else{

			System.out.println();
			System.out.println("Scenario : " + Scenario_Name);
			System.out.println("Result   : PASS");

			Scenario_Report.log(Status.PASS, "Scenario passed: " + Scenario_Name);
		}

		Cucumber_Report.flush(); // Writes Report_folder/report.html after every scenario.
		Report_Listen.log_report.remove();
	}

	@After
	public void Kill() {
		if (d != null) {
			d.quit();
			d = null;
		}
	}
}
