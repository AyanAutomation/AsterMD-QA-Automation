package AsterMD.Project.AsterMD;

import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Set;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import Listerners.Report_Listen;
import Locaters.Login_Locaters;
import Repeatative_codes.Repeat;

@Listeners(Listerners.Report_Listen.class)
public class Login extends Base {

@Test
public void login() throws IOException, InterruptedException {

	Repeat rp= new Repeat(d);

	try {

		Report_Listen.log_print_in_report().info("──────────────────── 🔐 USER LOGIN ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Scenario Title:</b> Login to the AsterMD application");
		Report_Listen.log_print_in_report().info("<b>Description:</b> Open the configured AsterMD application URL, retrieve the configured login credentials, authenticate the user and verify successful login.");
		Report_Listen.log_print_in_report().info("<b>Input:</b> Login credentials retrieved securely from the configured Data Reader.");
		Report_Listen.log_print_in_report().info("<b>Expected:</b> User should be authenticated successfully and the post-login confirmation should be displayed.");

		System.out.println("🔐 USER LOGIN");
		System.out.println();

		System.out.println("🔹 Starting AsterMD login flow.");
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 🧩 LOGIN LOCATOR INITIALIZATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Initialize the Login page locator class.");

		System.out.println("🧩 LOGIN LOCATOR INITIALIZATION");
		System.out.println();

		System.out.println("🔹 Step 1: Initializing Login page locators.");
		System.out.println();

		Login_Locaters lg = new Login_Locaters(d);

		Report_Listen.log_print_in_report().pass("✅ Login page locator class initialized successfully.");
		System.out.println("✅ Login page locator class initialized successfully.");
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 🔑 LOGIN CREDENTIAL RETRIEVAL ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Initialize the Data Reader and retrieve the configured Login ID and Password.");

		System.out.println("🔑 LOGIN CREDENTIAL RETRIEVAL");
		System.out.println();

		System.out.println("🔹 Step 2: Retrieving configured login credentials.");
		System.out.println();

		Data_Reader f = new Data_Reader();

		String Login_id = f.Data_Fetcher("Login_id");
		String Pass = f.Data_Fetcher("Pass");

		Report_Listen.log_print_in_report().pass("✅ Login credentials retrieved successfully without exposing credential values in the report.");
		System.out.println("✅ Login credentials retrieved successfully.");
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 🌐 APPLICATION ACCESS ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Navigate to the configured AsterMD application URL.");
		Report_Listen.log_print_in_report().info("<b>Target URL:</b> " + Target_url);

		System.out.println("🌐 APPLICATION ACCESS");
		System.out.println();

		System.out.println("🔹 Step 3: Navigating to application URL: " + Target_url);
		System.out.println();

		d.get(Target_url);

		Report_Listen.log_print_in_report().pass("✅ Target application URL opened successfully.");
		System.out.println("✅ Target application URL opened successfully.");
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 🔎 LOGIN PAGE VERIFICATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Verify that the application has successfully landed on the Login page.");

		System.out.println("🔎 LOGIN PAGE VERIFICATION");
		System.out.println();

		System.out.println("🔹 Step 4: Verifying Login page.");
		System.out.println();

		lg.Landed_in_Login_Page();

		Report_Listen.log_print_in_report().pass("✅ Application successfully landed on the Login page.");
		System.out.println("✅ Application successfully landed on the Login page.");
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 👤 LOGIN ID ENTRY ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Enter the configured Login ID into the Login ID field.");

		System.out.println("👤 LOGIN ID ENTRY");
		System.out.println();

		System.out.println("🔹 Step 5: Entering configured Login ID.");
		System.out.println();

		WebElement Login_ID_Field = lg.id_field();
		Login_ID_Field.sendKeys(Login_id);

		Report_Listen.log_print_in_report().pass("✅ Login ID entered successfully.");
		System.out.println("✅ Login ID entered successfully.");
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 🔒 PASSWORD ENTRY ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Enter the configured Password into the Password field.");

		System.out.println("🔒 PASSWORD ENTRY");
		System.out.println();

		System.out.println("🔹 Step 6: Entering configured Password.");
		System.out.println();

		WebElement Password_Field = lg.password_field();
		Password_Field.sendKeys(Pass);

		Report_Listen.log_print_in_report().pass("✅ Password entered successfully.");
		System.out.println("✅ Password entered successfully.");
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 🚀 LOGIN SUBMISSION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Click the Login button to submit the authentication request.");

		System.out.println("🚀 LOGIN SUBMISSION");
		System.out.println();

		System.out.println("🔹 Step 7: Clicking the Login button.");
		System.out.println();

		WebElement Login_Button = lg.Login_button();
		Login_Button.click();
     
		Report_Listen.log_print_in_report().pass("✅ Login button clicked successfully.");
		System.out.println("✅ Login button clicked successfully.");
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── ✅ LOGIN RESULT VERIFICATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Verify successful authentication using the post-login confirmation.");

		System.out.println("✅ LOGIN RESULT VERIFICATION");
		System.out.println();

		System.out.println("🔹 Step 8: Verifying successful login confirmation.");
		System.out.println();
        WebElement Authentication_Code_Page =lg.Authentication_Code_Page();
        rp.wait_for_invisibilty_of_theElement(Authentication_Code_Page); 
		rp.check_element_visibility(lg.login_confirmation, 5);
		
		Report_Listen.log_print_in_report().pass("✅ Login completed and login confirmation was verified successfully.");
		System.out.println("✅ Login completed and login confirmation was verified successfully.");
		System.out.println();

	} catch(IOException e) {

		String Failure_Reason = e.getMessage();
		if(Report_Listen.log_print_in_report() != null) Report_Listen.log_print_in_report().fail("❌ Login flow failed. Failure reason: " + Failure_Reason);

		System.out.println("❌ Login flow failed.");
		System.out.println();

		System.out.println("❌ Failure reason: " + Failure_Reason);
		System.out.println();

		throw e;

	} catch(RuntimeException e) {

		String Failure_Reason = e.getMessage();
		if(Report_Listen.log_print_in_report() != null) Report_Listen.log_print_in_report().fail("❌ Login flow failed. Failure reason: " + Failure_Reason);

		System.out.println("❌ Login flow failed.");
		System.out.println();

		System.out.println("❌ Failure reason: " + Failure_Reason);
		System.out.println();

		throw e;
	}
}





public void Google_Login(String Url, WebElement Sign_In_With_Google_Button, String Google_Email, String Google_Password, WebDriver d) throws IOException, InterruptedException {

	// Generic Google sign-in. The caller passes the sign-in page URL, its own "Sign in with Google" button (the locator-class field) and the Google account.

	Login_Locaters lg = new Login_Locaters(d);
	Repeat rp = new Repeat(d);

	System.out.println();
	System.out.println("---------------- GOOGLE SIGN-IN ----------------");
	Report_Listen.log_print_in_report().info("──────────────────── GOOGLE SIGN-IN ────────────────────");

	d.navigate().to(Url);
	rp.wait_for_theElement(Sign_In_With_Google_Button);

	Set<String> Windows_Before_Click = d.getWindowHandles();
	String App_Window = d.getWindowHandle();

	rp.movetoelement(Sign_In_With_Google_Button);
	Sign_In_With_Google_Button.click();
	
	
	
	Boolean Signin_option_Visibilty = rp.check_element_visibility(lg.Signin_Account_Suggestion, 2);

	if(Signin_option_Visibilty==true){
		
		WebElement SigninAccount_Suggestion = lg.Signin_Account_Suggestion;
		rp.movetoelement(SigninAccount_Suggestion);
		SigninAccount_Suggestion.click();
		
	     }
	else {
	
	
	
	// The AsterMD admin opens Google in a popup window; the Doctor Network Simulator opens it in the same tab.
	Set<String> Windows_After_Click = d.getWindowHandles();

	for(String Window : Windows_After_Click){

		if(!Windows_Before_Click.contains(Window)){

			d.switchTo().window(Window);

		}

	}

	WebElement Email_input = lg.Google_Email_input_box();

	System.out.println();
	System.out.println("Action : Google sign-in page displayed. Entering the Google account email.");
	Report_Listen.log_print_in_report().info("Google sign-in page displayed. Enter the Google account email.");
	rp.movetoelement(Email_input);
	Email_input.sendKeys(Google_Email);
	WebElement NExt_Button = lg.Google_Next_Button();
	rp.movetoelement(NExt_Button);
	NExt_Button.click();

	System.out.println();
	System.out.println("Result : Email entered and 'Next' clicked.");
	Report_Listen.log_print_in_report().pass("Google account email entered and 'Next' clicked. The credential value is not logged.");

	WebElement Password_input;

	try{
		Password_input = lg.Google_Password_field();
	}
	catch(StaleElementReferenceException Password_Field_Stale){
		System.out.println();
		System.out.println("Action : Google password field went stale while the password page loaded. Locating it again.");
		Report_Listen.log_print_in_report().info("Google password field went stale while the password page loaded | Retrying the locate step.");
		Password_input = lg.Google_Password_field();
	}

	System.out.println();
	System.out.println("Action : Password page displayed. Entering the Google account password.");
	Report_Listen.log_print_in_report().info("Password page displayed. Enter the Google account password.");
	rp.movetoelement(Password_input);
	Password_input.sendKeys(Google_Password);
	WebElement New_NExt_Button = lg.Google_Next_Button();
	rp.Scroll_to_element(New_NExt_Button);	
	rp.movetoelement(New_NExt_Button);
	New_NExt_Button.click();

	System.out.println();
	System.out.println("Result : Password entered and 'Next' clicked.");
	Report_Listen.log_print_in_report().pass("Google account password entered and 'Next' clicked. The credential value is not logged.");

	// Only the AsterMD admin shows the "Continue" consent screen after the password; the Doctor Network Simulator does not.
	Boolean Consent_Page_Visible = rp.check_element_visibility(lg.Google_Continue_Button, 5);

	if(Consent_Page_Visible){

		WebElement Continue_Button = lg.Google_Continue_Button();
		rp.movetoelement(Continue_Button);
		Continue_Button.click();
		rp.wait_for_invisibilty_of_theElement(Continue_Button);
		System.out.println();
		System.out.println("Result : Consent screen shown. 'Continue' clicked.");
		Report_Listen.log_print_in_report().pass("Google consent screen shown | 'Continue' clicked.");
		d.switchTo().window(App_Window);

		WebElement Signing_In_Badge = lg.Signing_In_Badge();
		rp.wait_for_invisibilty_of_theElement(Signing_In_Badge);

	}
	}
	

}
}
