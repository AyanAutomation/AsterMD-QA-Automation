package Locaters;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Repeatative_codes.Repeat;

public class Login_Locaters extends Repeat {

	@FindBy(xpath = "//*[text()='Welcome to AsterMD']")
	private WebElement Landed_in_Login_Page;

	@FindBy(id = "email")
	private WebElement id_field;

	@FindBy(id = "password")
	private WebElement password_field;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement Login_button;

	@FindBy(xpath = "//*[@class='header-profile-pill ']")
	public WebElement login_confirmation;
	
	@FindBy(xpath = "//*[contains(@class,'auth-error-alert')]")
	private WebElement Login_error_alert;
	
	@FindBy(id="code")
	private WebElement Authentication_Code_Page;

	@FindBy(xpath = "//div[text()='Sign in with Google']/..")
	public WebElement Sign_in_with_Google_Button;

	@FindBy(xpath = "//input[@type='text' and @name='identifier']")
	private WebElement Google_Email_input_box;

	@FindBy(xpath = "//*[text()='Next']/..")
	private WebElement Google_Next_Button;

	@FindBy(xpath = "//input[@type='password']")
	private WebElement Google_Password_field;

	@FindBy(xpath = "//*[text()='Continue']/..")
	public WebElement Google_Continue_Button;

	@FindBy(xpath = "//div[contains(@class,'signing-in-badge')]")
	private WebElement Signing_In_Badge;
	
	@FindBy(xpath = "//div[contains(@data-identifier,'ayan.sengupta@codeclouds.com')]")
	public WebElement Signin_Account_Suggestion;
	
	

	public Login_Locaters(WebDriver d) {
		super(d);
		PageFactory.initElements(d, this);
	}

	public WebElement Landed_in_Login_Page() {
		wait_for_theElement(Landed_in_Login_Page);
		return Landed_in_Login_Page;
	}

	public WebElement id_field() {
		wait_for_theElement(id_field);
		return id_field;
	}

	public WebElement password_field() {
		wait_for_theElement(password_field);
		return password_field;
	}

	public WebElement Login_button() {
		wait_for_theElement_to_be_clickable(Login_button);
		return Login_button;
	}

	public WebElement login_confirmation() {
		wait_for_theElement(login_confirmation);
		return login_confirmation;
	}

	public WebElement Login_error_alert() {
		wait_for_theElement(Login_error_alert);
		return Login_error_alert();
	}
	
	public WebElement Authentication_Code_Page() {
		wait_for_theElement(Authentication_Code_Page);
		return Authentication_Code_Page;
	}

	public WebElement Sign_in_with_Google_Button() {
		wait_for_theElement(Sign_in_with_Google_Button);
		return Sign_in_with_Google_Button;
	}

	public WebElement Google_Email_input_box() {
		wait_for_theElement(Google_Email_input_box);
		return Google_Email_input_box;
	}

	public WebElement Google_Next_Button() {
		wait_for_theElement(Google_Next_Button);
		return Google_Next_Button;
	}

	public WebElement Google_Password_field() {
		wait_for_theElement(Google_Password_field);
		return Google_Password_field;
	}

	public WebElement Google_Continue_Button() {
		wait_for_theElement(Google_Continue_Button);
		return Google_Continue_Button;
	}

	public WebElement Signing_In_Badge() {
		return Signing_In_Badge;
	}
}
