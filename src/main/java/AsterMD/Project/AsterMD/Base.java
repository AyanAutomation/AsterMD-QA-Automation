package AsterMD.Project.AsterMD;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {

	public WebDriver d;
	public String Target_url;
	public static WebDriver Suite_Driver; // Suite single session: the one browser every test method of the suite uses.
	public static String Suite_Window; // First tab of Suite_Driver; every test method starts back on it.
	public static Boolean Suite_Single_Session = false; // true only while a suite with <parameter name="Suite_Single_Session" value="true"/> runs.

	@BeforeMethod
	public void setup() throws IOException {
		Data_Reader f = new Data_Reader();
		String Browser = System.getProperty("Browser");
		if (Browser == null || Browser.isBlank()) Browser = System.getProperty("Browsername");
		if (Browser == null || Browser.isBlank()) Browser = f.Data_Fetcher("Browser");
		String Url_Property = System.getProperty("url");
		Target_url = Url_Property != null ? Url_Property : f.Data_Fetcher("Url");

		if(Suite_Single_Session == true){ // Suite single session: no new browser; this test gets the suite browser on its first tab, on the admin URL.
			d = Suite_Driver;
			Set<String> Open_Windows = d.getWindowHandles();
			for(String Open_Window : Open_Windows){
				if(Open_Window.equals(Suite_Window) == false){
					d.switchTo().window(Open_Window);
					d.close(); // Tab or popup the previous step left open (patient portal tab, Google sign-in popup).
				}
			}
			d.switchTo().window(Suite_Window);
			d.navigate().to(Target_url); // Signed-in session: redirects to the dashboard, so Side_Menu_Navigation skips the login. First test of the suite: the sign-in page opens and the login runs.
			ChromeDriver Suite_Chrome = (ChromeDriver) d;
			Map<String,Object> Focus_Emulation = new HashMap<String,Object>();
			Focus_Emulation.put("enabled", true);
			Suite_Chrome.executeCdpCommand("Emulation.setFocusEmulationEnabled", Focus_Emulation); // Long-lived window: the admin Copy button needs a focused page for the clipboard, even when another window is in front.
			System.out.println();
			System.out.println("================ SUITE SESSION | Suite browser reused | Admin URL opened ================");
			return;
		}

		String Browser_Name = Browser.trim().toLowerCase();
		if (Browser_Name.contains("chrome")) {
			
			WebDriverManager.chromedriver().setup(); // Automatically downloads/configures the compatible ChromeDriver.

			ChromeOptions options = new ChromeOptions(); // Creates ChromeOptions object to configure Chrome before browser launch.

			if(Browser_Name.contains("headless")){ // Checks whether Browser value also contains "headless", e.g. "Chrome Headless".

				options.addArguments("--headless=new"); // Starts Chrome without opening the visible browser UI.
			}

			Map<String,Object> Chrome_Prefs = new HashMap<String,Object>(); // Chrome profile preferences applied at launch.
			Chrome_Prefs.put("signin.allowed", false); // Disables browser sign-in, so Chrome never shows the native "Sign in to Chrome?" dialog after a Google web login.
			Chrome_Prefs.put("signin.allowed_on_next_startup", false); // Chrome resets signin.allowed from this value at startup, so both are required.
			options.setExperimentalOption("prefs", Chrome_Prefs); // Passes the preferences to ChromeDriver.

			d = new ChromeDriver(options); // Launches Chrome using the configured ChromeOptions.

		} 
		
		if (Browser_Name.contains("firefox")) {
			
			WebDriverManager.firefoxdriver().setup();
			FirefoxOptions options = new FirefoxOptions();
			
			if(Browser_Name.contains("headless")){
				options.addArguments("-headless");
			}
			
			d = new FirefoxDriver(options);
		}
		
		if(Browser_Name.contains("edge")){
			
			WebDriverManager.edgedriver().setup();
			EdgeOptions options = new EdgeOptions();
			
			if(Browser_Name.contains("headless")){
				options.addArguments("--headless=new");
			}
			
			d = new EdgeDriver(options);
		}
		
		d.manage().window().maximize();
	}

	
	
	@AfterMethod(alwaysRun = true) // Runs after every TestNG test method even when the test fails.
	public void Kill() {
		if(Suite_Single_Session == true){ // Suite single session: the browser stays open for the next step; Suite_Session_Kill() quits it after the suite.
			return;
		}
		if (d != null) {
   
	 
      d.quit(); // Commented out so the browser stays open after the test.
			
		}
	}

	@BeforeSuite // Runs once per suite. Only a suite XML with <parameter name="Suite_Single_Session" value="true"/> turns it on; every other suite keeps a new browser per test method.
	@Parameters("Suite_Single_Session")
	public void Suite_Session_setup(@Optional("false") String Suite_Single_Session_Value) throws IOException {
		Boolean Suite_Session_Switch = Boolean.parseBoolean(Suite_Single_Session_Value);
		if(Suite_Session_Switch == true){
			setup(); // Base's browser launch, once for the whole suite (the flag is still false here, so it launches).
			Suite_Driver = d;
			Suite_Single_Session = true;
			Suite_Window = d.getWindowHandle();
			System.out.println();
			System.out.println("================ SUITE SESSION | Browser launched once for the whole suite ================");
		}
	}

	@AfterSuite(alwaysRun = true) // Runs once after the last test of the suite, even when tests fail.
	public void Suite_Session_Kill() {
		if(Suite_Single_Session == true){
			System.out.println();
			System.out.println("================ SUITE SESSION | Suite finished - quitting the suite browser (d.quit) ================");
			Suite_Single_Session = false;
			Suite_Driver.quit();
		}
	}

}