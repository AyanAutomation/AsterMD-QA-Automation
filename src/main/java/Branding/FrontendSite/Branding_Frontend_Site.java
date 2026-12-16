package Branding.FrontendSite;

import java.io.IOException;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import AsterMD.Project.AsterMD.Base_Single_Session;
import AsterMD.Project.AsterMD.Data_Reader;

import Locaters.Branding_Frontend_Site_Locaters;

import Repeatative_codes.Repeat;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Listerners.Report_Listen;

@Listeners(Listerners.Report_Listen.class)
public class Branding_Frontend_Site extends Base_Single_Session{

	// Footer "Book a Demo" lead datasets: @DataProvider for Footer_Form_Fillup (one test run per row; Base_Single_Session keeps all rows in one browser).
	// Happy rows = one realistic lead per email domain; emails must be REAL deliverable inboxes you own
	// (the form's /api/verify-email checks mailbox existence; proton.me and aol were rejected in testing).
	// Negative rows put the payload in Name, Company, Email and Message at once to check sanitisation.
	@DataProvider
	public Object[][] Branding_Footer_Form_Data(){

	TreeMap<String,String> Lead_Business_Domain = new TreeMap<String,String>();
	Lead_Business_Domain.put("Name", "Ethan Brooks");
	Lead_Business_Domain.put("Company", "Brightpath Telehealth");
	Lead_Business_Domain.put("Email", "ethan.brooks@brightpathtelehealth.com");
	Lead_Business_Domain.put("Country", "United States");
	Lead_Business_Domain.put("Phone", "2125550173");
	Lead_Business_Domain.put("Message", "Hi, we are launching a virtual primary-care service in the US and comparing white-label telehealth platforms. Could we get a demo of AsterMD? Keen on HIPAA readiness, e-prescriptions and the free trial.");
	Lead_Business_Domain.put("Category", "Happy");
	Lead_Business_Domain.put("Expected", "Submitted");

	TreeMap<String,String> Lead_Gmail = new TreeMap<String,String>();
	Lead_Gmail.put("Name", "Olivia Bennett");
	Lead_Gmail.put("Company", "MediConnect Health");
	Lead_Gmail.put("Email", "olivia.bennett@gmail.com");
	Lead_Gmail.put("Country", "United Kingdom");
	Lead_Gmail.put("Phone", "7700900123");
	Lead_Gmail.put("Message", "Hello, we run a digital health service in the UK and are evaluating a new telehealth backend. Could we arrange a demo? We would like to understand GDPR handling, intake forms and doctor-network integrations.");
	Lead_Gmail.put("Category", "Happy");
	Lead_Gmail.put("Expected", "Submitted");

	TreeMap<String,String> Lead_Yahoo = new TreeMap<String,String>();
	Lead_Yahoo.put("Name", "Liam Walker");
	Lead_Yahoo.put("Company", "Kauri Health");
	Lead_Yahoo.put("Email", "liam.walker@yahoo.com");
	Lead_Yahoo.put("Country", "New Zealand");
	Lead_Yahoo.put("Phone", "211234567");
	Lead_Yahoo.put("Message", "Hi, we are a New Zealand telehealth provider looking to modernise our platform. Could we book a demo? Interested in the free trial, API-first setup and CRM integration.");
	Lead_Yahoo.put("Category", "Happy");
	Lead_Yahoo.put("Expected", "Submitted");

	TreeMap<String,String> Lead_Outlook = new TreeMap<String,String>();
	Lead_Outlook.put("Name", "Mia Thompson");
	Lead_Outlook.put("Company", "CoastCare Telehealth");
	Lead_Outlook.put("Email", "mia.thompson@outlook.com");
	Lead_Outlook.put("Country", "Australia");
	Lead_Outlook.put("Phone", "491570006");
	Lead_Outlook.put("Message", "Hi team, we are scaling a telehealth service in Australia and assessing white-label platforms. Would love a demo of AsterMD focused on branding, teleforms and pharmacy integrations.");
	Lead_Outlook.put("Category", "Happy");
	Lead_Outlook.put("Expected", "Submitted");

	TreeMap<String,String> Lead_Hotmail = new TreeMap<String,String>();
	Lead_Hotmail.put("Name", "Lena Hofmann");
	Lead_Hotmail.put("Company", "VitalCare Digital");
	Lead_Hotmail.put("Email", "lena.hofmann@hotmail.com");
	Lead_Hotmail.put("Country", "Germany");
	Lead_Hotmail.put("Phone", "15123456789");
	Lead_Hotmail.put("Message", "Hi, we are a Berlin-based digital health company evaluating an API-first telehealth backend for the European market. Could you show us a demo and share details on integrations and compliance?");
	Lead_Hotmail.put("Category", "Happy");
	Lead_Hotmail.put("Expected", "Submitted");

	TreeMap<String,String> Lead_ProtonMail = new TreeMap<String,String>();
	Lead_ProtonMail.put("Name", "Noah Patel");
	Lead_ProtonMail.put("Company", "Rimu Telecare");
	Lead_ProtonMail.put("Email", "noah.patel@proton.me");
	Lead_ProtonMail.put("Country", "New Zealand");
	Lead_ProtonMail.put("Phone", "212345678");
	Lead_ProtonMail.put("Message", "Hello, we are a Wellington-based telehealth provider looking to upgrade our platform. Could we book a demo? Interested in the free trial, API-first setup and CRM integration.");
	Lead_ProtonMail.put("Category", "Happy");
	Lead_ProtonMail.put("Expected", "Submitted (proton.me may be rejected by email verification)");

	TreeMap<String,String> Lead_iCloud = new TreeMap<String,String>();
	Lead_iCloud.put("Name", "Aoife Gallagher");
	Lead_iCloud.put("Company", "Clarion Telecare");
	Lead_iCloud.put("Email", "aoife.gallagher@icloud.com");
	Lead_iCloud.put("Country", "Ireland");
	Lead_iCloud.put("Phone", "851234567");
	Lead_iCloud.put("Message", "Hello, we are a Dublin-based digital health startup planning to offer remote consultations across Ireland and the EU. We would love a demo of AsterMD and details on GDPR handling and integrations.");
	Lead_iCloud.put("Category", "Happy");
	Lead_iCloud.put("Expected", "Submitted");

	TreeMap<String,String> Lead_GMX = new TreeMap<String,String>();
	Lead_GMX.put("Name", "Sven de Vries");
	Lead_GMX.put("Company", "ZorgLink Health");
	Lead_GMX.put("Email", "sven.devries@gmx.com");
	Lead_GMX.put("Country", "Netherlands");
	Lead_GMX.put("Phone", "612345678");
	Lead_GMX.put("Message", "Hi, we are an Amsterdam health-tech company evaluating a headless telehealth platform for the European market. Could you show us a demo and share information on integrations and compliance?");
	Lead_GMX.put("Category", "Happy");
	Lead_GMX.put("Expected", "Submitted");

	TreeMap<String,String> Negative_HTML = new TreeMap<String,String>();
	Negative_HTML.put("Name", "<h1>Big Heading</h1><b>bold</b>");
	Negative_HTML.put("Company", "<h1>Big Heading</h1><b>bold</b>");
	Negative_HTML.put("Email", "<h1>Big Heading</h1><b>bold</b>@test.com");
	Negative_HTML.put("Country", "United States");
	Negative_HTML.put("Phone", "2125550100");
	Negative_HTML.put("Message", "<h1>Big Heading</h1><b>bold</b> <i>italic</i> <u>underline</u>");
	Negative_HTML.put("Category", "Negative");
	Negative_HTML.put("Expected", "Blocked - HTML or script content is not allowed");

	TreeMap<String,String> Negative_JavaScript = new TreeMap<String,String>();
	Negative_JavaScript.put("Name", "<script>alert(document.domain)</script>");
	Negative_JavaScript.put("Company", "<script>alert(document.domain)</script>");
	Negative_JavaScript.put("Email", "<script>alert(1)</script>@test.com");
	Negative_JavaScript.put("Country", "United States");
	Negative_JavaScript.put("Phone", "2125550101");
	Negative_JavaScript.put("Message", "<script>alert(document.domain)</script><img src=x onerror=alert(1)>");
	Negative_JavaScript.put("Category", "Negative");
	Negative_JavaScript.put("Expected", "Blocked - HTML or script content is not allowed");

	TreeMap<String,String> Negative_Unicode_Emoji = new TreeMap<String,String>();
	Negative_Unicode_Emoji.put("Name", "Zalgo t͓͓est 😀🔥👍🤬");
	Negative_Unicode_Emoji.put("Company", "日本語 Αμεγα 😀🔥");
	Negative_Unicode_Emoji.put("Email", "😀日本@test.com");
	Negative_Unicode_Emoji.put("Country", "United States");
	Negative_Unicode_Emoji.put("Phone", "2125550102");
	Negative_Unicode_Emoji.put("Message", "Zalgo t͓͓e͓st 😀🔥👍🤬 日本語 Αμεγα العربية");
	Negative_Unicode_Emoji.put("Category", "Negative");
	Negative_Unicode_Emoji.put("Expected", "Accepted/sanitised - verify rendering in admin email");

	TreeMap<String,String> Negative_Unicode_Art = new TreeMap<String,String>();
	Negative_Unicode_Art.put("Name", "█▓▒░█");
	Negative_Unicode_Art.put("Company", "⣿⣿⣿ ▀▄█");
	Negative_Unicode_Art.put("Email", "█▓▒@test.com");
	Negative_Unicode_Art.put("Country", "United States");
	Negative_Unicode_Art.put("Phone", "2125550103");
	Negative_Unicode_Art.put("Message", "█▓▒░ ▁▂▃▄▅▆▇█ ⣿⣿⣿⣿ ╚══╝");
	Negative_Unicode_Art.put("Category", "Negative");
	Negative_Unicode_Art.put("Expected", "Accepted/sanitised - verify rendering in admin email");

	TreeMap<String,String> Negative_Markdown = new TreeMap<String,String>();
	Negative_Markdown.put("Name", "# Heading **bold**");
	Negative_Markdown.put("Company", "**bold** _italic_ [x](https://x.co)");
	Negative_Markdown.put("Email", "[click](https://x.co)@test.com");
	Negative_Markdown.put("Country", "United States");
	Negative_Markdown.put("Phone", "2125550104");
	Negative_Markdown.put("Message", "# Heading\n**bold** _italic_ ~~strike~~ [click](https://x.co) ![img](https://x.co/i.png) > quote `code`");
	Negative_Markdown.put("Category", "Negative");
	Negative_Markdown.put("Expected", "Accepted as text - should not render markdown");

	return new Object[][] {
	{ Lead_Business_Domain }, /*
	{ Lead_Gmail },
	{ Lead_Yahoo },
	{ Lead_Outlook },
	{ Lead_Hotmail },
	{ Lead_ProtonMail },
	{ Lead_iCloud },
	{ Lead_GMX }, 
	{ Negative_HTML },
	{ Negative_JavaScript },
	{ Negative_Unicode_Emoji },
	{ Negative_Unicode_Art },
	{ Negative_Markdown }, */
	};
	}
	
	
	
	
    public Boolean AsterMD_Home_Page_Lander() throws IOException{
	
    	Branding_Frontend_Site_Locaters p = new Branding_Frontend_Site_Locaters(d);
    	Data_Reader f = new Data_Reader();
    	Repeat rp = new Repeat(d);
    	
    	String Betaurl= f.Data_Fetcher("Beta_Branding_Url");
	
    	String URL;
    	String Branding_Url_Property = System.getProperty("branding_url");
    	if(Branding_Url_Property!=null){
    		URL = Branding_Url_Property;
    	}
    	else{
    		URL = Betaurl;
    	}
    	
    	d.get(URL);
    	
	    Boolean Landing_confirmation = rp.check_element_visibility(p.Home_Page_land_confirmation, 9);
	    Permission_Allow_Popup_Handling();
	    return Landing_confirmation;
	
	
      }	
	
    
    
    
	 @Test(dataProvider="Branding_Footer_Form_Data")
	 public void Footer_Form_Fillup(TreeMap<String,String> Data) throws IOException{
		 
		 
		 Branding_Frontend_Site_Locaters p = new Branding_Frontend_Site_Locaters(d);
		 SoftAssert softAssert = new SoftAssert();
		 Repeat rp = new Repeat(d);
		 
		 

		 String Name = Data.get("Name");
		 String Company = Data.get("Company");
		 String Email = Data.get("Email");
		 String Phone = Data.get("Phone");
		 String Message = Data.get("Message");
		 String Category = Data.get("Category");
		 String Expected = Data.get("Expected");
		 
		 
		 
		 System.out.println();
		 System.out.println("################ DATASET : " + Category + " | " + Name + " ################");
		 Report_Listen.log_print_in_report().info("Dataset | Category: " + Category + " | Name: " + Name + " | Email: " + Email);
		 
		 
		 
		
		 
		 
		 
		 Boolean Landing_confirmation =	 AsterMD_Home_Page_Lander();    
		 
		 if(Landing_confirmation==true){
		    	
		    	WebElement FooterFormSection = p.Footer_form_section();
		    	
		    	rp.Scroll_to_element(FooterFormSection);
		    	rp.movetoelement(FooterFormSection);
		    	
		    	WebElement Form = FooterFormSection.findElement(By.xpath(".//form"));
		    	rp.wait_for_theElement(Form);
		    	rp.movetoelement(Form);
		    	
		    	List<WebElement> Inputs=p.inputs(Form);
		    	WebElement Message_Field = p.Message_field(Form);

		    	WebElement Name_Input = Inputs.get(0);
		    	rp.movetoelement(Name_Input);
		    	Name_Input.clear();
		    	Name_Input.sendKeys(Name);

		    	WebElement Company_Input = Inputs.get(1);
		    	rp.movetoelement(Company_Input);
		    	Company_Input.clear();
		    	Company_Input.sendKeys(Company);

		    	WebElement Email_Input = Inputs.get(2);
		    	rp.movetoelement(Email_Input);
		    	Email_Input.clear();
		    	Email_Input.sendKeys(Email);

		    	WebElement Phone_Input = Inputs.get(3);
		    	rp.movetoelement(Phone_Input);
		    	Phone_Input.clear();
		    	Phone_Input.sendKeys(Phone);

		    	rp.movetoelement(Message_Field);
		    	Message_Field.clear();
		    	Message_Field.sendKeys(Message);

		    	System.out.println();
		    	System.out.println("---------------- FOOTER FORM FILLED ----------------");
		    	System.out.println("Category : " + Category);
		    	System.out.println("Name     : " + Name);
		    	System.out.println("Company  : " + Company);
		    	System.out.println("Email    : " + Email);
		    	System.out.println("Phone    : " + Phone);
		    	Report_Listen.log_print_in_report().info("Footer form filled | Category: " + Category + " | Name: " + Name + " | Company: " + Company + " | Email: " + Email + " | Phone: " + Phone);
		    	
		    	WebElement Email_Checking_Spinner = p.Email_Checking_Spinner();
		    	rp.wait_for_invisibilty_of_theElement(Email_Checking_Spinner);
		    	
		    	WebElement Submit_Button = p.Submit_Button();
		    	rp.movetoelement(Submit_Button);
		    	Submit_Button.click();

		    	System.out.println("Action   : Submit (Request a Demo) clicked.");
		    	Report_Listen.log_print_in_report().info("Submit clicked | Category: " + Category + " | Expected: " + Expected);
		    	
		    	Boolean Email_Error_visibility = rp.check_element_visibility(p.Demo_Email_Error_Message, 4);
		    	
		    	if(Email_Error_visibility==true){
		    		
		    	WebElement Email_Error_Message = p.Demo_Email_Error_Message();
		    	String Email_Error_Text = Email_Error_Message.getText().trim();
		    	
		    	System.out.println();
		    	System.out.println("---------------- EMAIL ERROR AFTER SUBMIT ----------------");
		    	System.out.println("Email    : " + Email);
		    	System.out.println("Error    : " + Email_Error_Text);
		    	Report_Listen.log_print_in_report().info("Email error shown after Submit | Email: " + Email + " | Error: " + Email_Error_Text);
		    	
		    	Boolean main_flag = rp.check_element_visibility(p.Mail_flag, 2);
		    	int Email_Retry_Count = 0;
		    	int Email_Retry_Limit = 3;
		    	
		    	System.out.println("Flag     : Verification flag shown: " + main_flag + " (true = the site could not verify the mailbox and ignores Submit; it stops checking after 2 failed checks)");
		    	Report_Listen.log_print_in_report().info("Email verification flag shown: " + main_flag + " | Email: " + Email);
		    	
		    	while(main_flag==true && Email_Retry_Count < Email_Retry_Limit) {
		    		
		    		Email_Retry_Count++;
		    		
		    		rp.movetoelement(Email_Input);
			    	Email_Input.clear();
			    	Email_Input.sendKeys(Email);
			    	rp.movetoelement(Submit_Button);
			    	Submit_Button.click();
			    	
			    	rp.wait_for_invisibilty_of_theElement(Email_Checking_Spinner);
			    	WebElement Mail_Flag_Icon = p.Mail_flag();
			    	main_flag = rp.check_element_visibility(Mail_Flag_Icon, 3);
			    	
			    	System.out.println("Retry " + Email_Retry_Count + "  : Email re-entered and Submit clicked | Verification flag still shown: " + main_flag);
			    	Report_Listen.log_print_in_report().info("Email re-entry " + Email_Retry_Count + " of " + Email_Retry_Limit + " | Email: " + Email + " | Verification flag still shown: " + main_flag);
		    	
		    	}
		    	
		    	WebElement Mail_Flag_After_Retries = p.Mail_flag();
		    	Boolean Email_Flag_After_Retries = rp.check_element_visibility(Mail_Flag_After_Retries, 2);
		    	
		    	if(Email_Flag_After_Retries == true){
		    		System.out.println();
		    		System.out.println("Expected : Email verification flag cleared so the form can be submitted");
		    		System.out.println("Actual   : Email still flagged after " + Email_Retry_Count + " re-entries - the form was not submitted");
		    		System.out.println("Result   : FAIL");
		    		Report_Listen.log_print_in_report().fail("Email still flagged after " + Email_Retry_Count + " re-entries | Email: " + Email + " | Form not submitted");
		    		softAssert.fail("Email still flagged by the site's verification after " + Email_Retry_Count + " re-entries | Email: " + Email);
		    	}
		    	}
		    	

		    	if(Category.equals("Happy")){

		    		System.out.println("Waiting up to 120s for the success toast (solve the reCAPTCHA challenge if it is shown).");
		    		Report_Listen.log_print_in_report().info("Waiting up to 120s for success toast (solve reCAPTCHA if shown) | Email: " + Email);

		    		Boolean Submitted = rp.check_element_visibility(p.Success_Toast, 120);

		    		if(Submitted==true){
		    			String Toast_Text = p.Success_Toast.getText().trim();
		    			System.out.println();
		    			System.out.println("---------------- HAPPY SUBMISSION ----------------");
		    			System.out.println("Expected : Lead submitted (success toast shown)");
		    			System.out.println("Actual   : " + Toast_Text);
		    			System.out.println("Result   : PASS");
		    			Report_Listen.log_print_in_report().pass("Lead submitted | Email: " + Email + " | Toast: " + Toast_Text + " | Result: PASS");
		    		}
		    		else{
		    			System.out.println();
		    			System.out.println("---------------- HAPPY SUBMISSION ----------------");
		    			System.out.println("Expected : Lead submitted (success toast shown)");
		    			System.out.println("Actual   : Success toast not shown within 120s (reCAPTCHA unsolved, or email rejected)");
		    			System.out.println("Result   : FAIL");
		    			Report_Listen.log_print_in_report().fail("Lead not submitted | Email: " + Email + " | Reason: success toast not shown within 120s (reCAPTCHA unsolved or email rejected). Expected: " + Expected);
		    			softAssert.fail("Happy lead not submitted (no success toast within 120s) | Email: " + Email);
		    		}
		    	}
		    	
		    	else{

		    		Boolean Errors_Shown = rp.check_element_visibility(p.Field_Errors, 10);

		    		System.out.println();
		    		System.out.println("---------------- NEGATIVE PAYLOAD (sanitisation check) ----------------");
		    		System.out.println("Category : " + Category);
		    		System.out.println("Expected : " + Expected);

		    		  if(Errors_Shown==true){
		    			rp.error_message_checker(p.Field_Errors);
		    			Report_Listen.log_print_in_report().info("Negative payload | Category: " + Category + " | Inline field validation errors shown (messages printed to console).");
		    		    }
		    		else{
		    			System.out.println("Actual   : No inline field validation error shown - the value was accepted at field level (verify sanitisation in the admin email).");
		    			Report_Listen.log_print_in_report().info("Negative payload | Category: " + Category + " | No inline field error - accepted at field level; verify sanitisation in the admin email.");
		    		    }  

		    		 if(Expected.contains("Blocked")){
		    			softAssert.assertTrue(Errors_Shown, "Negative payload should be blocked with an inline validation error | Category: " + Category);
		    		}
		    	}
		    	
		    	
		    	
		    	
		    }
		 
		 
		 
		 
		 softAssert.assertAll();
	 }
	


	 public void Permission_Allow_Popup_Handling(){

		    Branding_Frontend_Site_Locaters p = new Branding_Frontend_Site_Locaters(d);
			Repeat rp = new Repeat(d);
			
			
		   Boolean Visibility_Of_Permission_popup = rp.check_element_visibility(p.Demo_Cookie_Reject_Optional, 12);	
			
			
		   if(Visibility_Of_Permission_popup==true) {
		   
			WebElement Cookie_Button=p.Demo_Cookie_Reject_Optional ;
			Cookie_Button.click();
			
			System.out.println();
			System.out.println("---------------- COOKIE CONSENT ----------------");
			System.out.println("Action   : Cookie consent banner shown - 'Reject Optional' clicked.");
			Report_Listen.log_print_in_report().info("Cookie consent banner shown | Action: Reject Optional clicked");
		   }
		   else{
			
			System.out.println();
			System.out.println("---------------- COOKIE CONSENT ----------------");
			System.out.println("Actual   : Cookie consent banner not shown within 12s (expected after the first row: the choice is kept in this browser session).");
			Report_Listen.log_print_in_report().info("Cookie consent banner not shown within 12s | The choice is kept in this browser session");
		   }






}
	 
	 
	 
	 
}	 
