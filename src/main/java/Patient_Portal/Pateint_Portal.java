package Patient_Portal;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.io.File;
import java.net.URI;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import AsterMD.Project.AsterMD.Patient_Module;
import AsterMD.Project.AsterMD.Treatment_Module;
import Doctor_network.Doctor_network;
import Listerners.Report_Listen;
import Locaters.Patient_Module_Locaters;
import Locaters.Patient_Portal_Locaters;
import Locaters.Product_Module_Locaters;
import Locaters.Treatment_Module_Locaters;
import Repeatative_codes.Repeat;
import Store.Frontend_Store_Front;




public class Pateint_Portal extends Frontend_Store_Front{

    public String Patient_Portal_Credentials_Setup_Via_Yopmail(String Patient_Email, String Patient_Password) throws Exception{

	Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
	Repeat rp = new Repeat(d);

	int At_Sign_Index = Patient_Email.indexOf("@");
	String Inbox_Name = Patient_Email.substring(0, At_Sign_Index);

	System.out.println();
	System.out.println("---------------- PATIENT PORTAL ACCESS ----------------");
	System.out.println("Patient Email : " + Patient_Email);
	Report_Listen.log_print_in_report().info("Starting Patient Portal access | Patient: " + Patient_Email + " | First path: Admin Portal Access URL");

 // try{

		System.out.println();
		System.out.println("Login Path : Admin Portal Access URL");
		Report_Listen.log_print_in_report().info("Trying Admin Portal Access URL | Patient: " + Patient_Email);

		patient_portal_login_via_Admin(Patient_Email);
		
		 
		Boolean Tab_Visible =rp.check_element_visibility(p.Header_Tab, 12);
		
		if(Tab_Visible) {
		
		p.Header_Tab();

		System.out.println();
		System.out.println("Admin Portal Access | Patient: " + Patient_Email + " | Result: PASS");
		Report_Listen.log_print_in_report().pass("Admin Portal Access | Patient: " + Patient_Email + " | Patient Portal header verified | Result: PASS");

		return "Admin_login";}
		
		else{
			
			return null;
		}
		
   //   }
	
	/*  catch(Exception Admin_Login_Error){

		System.out.println();
		System.out.println("Admin Portal Access | Result: FALLBACK | Reason: " + Admin_Login_Error.getClass().getSimpleName());
		System.out.println("Next Path : Yopmail credential setup");
		Report_Listen.log_print_in_report().info("Admin Portal Access fallback | Patient: " + Patient_Email + " | Reason: " + Admin_Login_Error.getClass().getSimpleName() + " | Next path: Yopmail credential setup");

		d.switchTo().defaultContent();
		d.navigate().to("https://yopmail.com/en/");

		WebElement Inbox_Search = p.Yopmail_Inbox_Search();
		WebElement Open_Inbox = p.Yopmail_Open_Inbox();

		Inbox_Search.clear();
		Inbox_Search.sendKeys(Inbox_Name);
		rp.movetoelement(Open_Inbox);
		Open_Inbox.click();
		Thread.sleep(800);

		System.out.println();
		System.out.println("---------------- YOPMAIL INBOX ----------------");
		System.out.println("Inbox : " + Patient_Email);
		Report_Listen.log_print_in_report().info("Yopmail inbox opened | Patient: " + Patient_Email);

		WebElement Refresh_Button = p.Yopmail_Refresh();
		rp.movetoelement(Refresh_Button);
		Refresh_Button.click();

		WebElement Inbox_Frame = p.Yopmail_Inbox_Frame();
		d.switchTo().frame(Inbox_Frame);

		WebElement First_Mail = p.Yopmail_First_Mail();
		rp.movetoelement(First_Mail);
		First_Mail.click();

		d.switchTo().defaultContent();

		WebElement Message_Frame = p.Yopmail_Message_Frame();
		d.switchTo().frame(Message_Frame);

		WebElement Mail_Body = p.Yopmail_Message_Body();
		String Email_Content = Mail_Body.getText();

		Matcher Reset_Link = Pattern.compile("https://testdemo\\.logistial\\.com/set-password\\?token=[A-Za-z0-9._~-]+").matcher(Email_Content);
		Boolean Link_Found = Reset_Link.find();

		if(Link_Found == true){

			System.out.println();
			System.out.println("Password setup link | Result: PASS");
			Report_Listen.log_print_in_report().pass("Patient Portal password setup link retrieved successfully.");

		}

		if(Link_Found == false){

			System.out.println();
			System.out.println("Result : FAIL | Reason: Password setup link not found in Yopmail.");
			Report_Listen.log_print_in_report().fail("Password setup link not found for: " + Patient_Email);
			d.switchTo().defaultContent();
			throw new IllegalStateException("Password setup link not found in the latest email for: " + Patient_Email);

		}

		String Password_Setup_URL = Reset_Link.group();

		d.switchTo().defaultContent();
		d.navigate().to(Password_Setup_URL);

		WebElement Password_Field = p.Portal_Password();
		WebElement Confirm_Password_Field = p.Portal_Confirm_Password();

		Password_Field.sendKeys(Patient_Password);
		Confirm_Password_Field.sendKeys(Patient_Password);

		WebElement Continue_Button = p.Portal_Continue_Button();
		rp.movetoelement(Continue_Button);
		Continue_Button.click();

		p.Portal_Login_Title();

		System.out.println();
		System.out.println("---------------- CREDENTIAL SETUP ----------------");
		System.out.println("Patient  : " + Patient_Email);
		System.out.println("Password : Configured");
		System.out.println("Login    : Page displayed");
		System.out.println("Result   : PASS");
		Report_Listen.log_print_in_report().pass("Patient Portal credentials configured through Yopmail | Patient: " + Patient_Email);

		return "yopmail_login";

	} */
        
		
}
   
   
   
   public void patient_portal_login_via_Admin( String Patient_data ) throws Exception{
	 
	 Patient_Module_Locaters p = new Patient_Module_Locaters(d);
	 Repeat rp = new Repeat(d);

	 
	 String Patient_mailid =  Patient_data;
	 
	 Side_Menu_Navigation("Patients");
	 
	 List<WebElement> rows_before_search=p.Table_Rows();
	 
	 WebElement Search_box = p.Search();
	 Search_box.clear();
	 Search_box.sendKeys(Patient_mailid);
	 
	 Thread.sleep(2000);
	 
	 List<WebElement> Rows;
	 
	try { 
		
	 Rows = p.Table_Rows();
	 
	 }
	catch(Exception row_fetch)
	{ 
		Rows = p.Table_Rows();
	
	}	 
	 MainLoop:
	 for(WebElement Row:Rows){
		 
		 WebElement Eye_button=Row.findElement(By.xpath(".//a"));
		 List<WebElement> Cells = Row.findElements(By.xpath(".//td[contains(@class,'ant-table-cell-ellipsis')]"));
		 
		 for(WebElement Cell:Cells){
			 
			 String Cell_Text=Cell.getText().trim();
			 
			 if(Cell_Text.contains(Patient_mailid)) {
				 
				 rp.movetoelement(Eye_button);
				 Eye_button.click();
				  break MainLoop;
			 
			 }
		 }
	 }
	
	 
	 WebElement Edit_Button = p.Patient_Details_Edit_Button();
     rp.wait_for_theElement_to_be_clickable(Edit_Button);
     rp.Scroll_Down();
	 WebElement patient_portal_access_button =p.Dropdown_Patient_url_access_button();
	 rp.movetoelement(patient_portal_access_button);
	 patient_portal_access_button.click();
	 
	 WebElement Copy_Element = p.Copy_Address_dropdown_Element();
	 Copy_Element.click(); 
	 
	 Boolean Copy_Confirmation= rp.check_element_visibility(p.Text_Copy_Complete, 5);	 
	 
	 if(Copy_Confirmation) {
	 Toolkit Default_Toolkit = Toolkit.getDefaultToolkit();
	 Clipboard System_Clipboard = Default_Toolkit.getSystemClipboard();
	 Object Clipboard_Data = System_Clipboard.getData(DataFlavor.stringFlavor);
	 String Portal_URL = ((String) Clipboard_Data).trim();
	 URI Portal_Address = URI.create(Portal_URL);

	 String Portal_Scheme = Portal_Address.getScheme();
	 String Portal_Host = Portal_Address.getHost();
	 if(!"https".equalsIgnoreCase(Portal_Scheme) || Portal_Host == null){

	 	throw new IllegalStateException("Clipboard does not contain a valid HTTPS Patient Portal URL.");

	 }
	 String Portal_URL_For_Log = Portal_URL.split("[?#]", 2)[0];

	 System.out.println();
	 System.out.println("Admin Portal Access URL | Patient: " + Patient_mailid + " | Copied URL: " + Portal_URL_For_Log);
	 Report_Listen.log_print_in_report().info("Admin Portal Access URL | Patient: " + Patient_mailid + " | Copied URL: " + Portal_URL_For_Log);
	 d.switchTo().newWindow(WindowType.TAB);
	 d.navigate().to(Portal_URL);
	 Boolean Login_Progress_Visibility = rp.check_element_visibility(p.patient_login_progress, 5);
	 if(Login_Progress_Visibility == true){
	 WebElement Progress_Element = p.patient_login_progress();
	 rp.wait_for_invisibilty_of_theElement(Progress_Element);
	 }
	 
	 
	 }
 }



   public void Patient_Portal_Login(TreeMap<String,String> Patient_Data, TreeMap<String,String> Product_Data) throws Exception{

	Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
	Repeat rp = new Repeat(d);

	String Patient_Email = Patient_Data.get("Email");
	String First_Name = Patient_Data.get("First Name");
	String Last_Name = Patient_Data.get("Last Name");
	String Patient_Name = First_Name + " " + Last_Name;
	String Product_Name = Product_Data.get("Product Name");
	String Patient_Password = Patient_Data.get("Patient Password");

	System.out.println();
	System.out.println("---------------- PATIENT PORTAL LOGIN ----------------");
	System.out.println("Patient Name  : " + Patient_Name);
	System.out.println("Patient Email : " + Patient_Email);
	System.out.println("Product       : " + Product_Name);
	Report_Listen.log_print_in_report().info("Starting Patient Portal Login | Patient: " + Patient_Name + " | Email: " + Patient_Email + " | Product: " + Product_Name);

	String Status = Patient_Portal_Credentials_Setup_Via_Yopmail(Patient_Email, Patient_Password);

	if(Status.contains("Admin_login")){

		p.Header_Tab();

		System.out.println();
		System.out.println("Patient Portal Login | Path: Admin Portal Access URL | Patient: " + Patient_Name + " | Result: PASS");
		Report_Listen.log_print_in_report().pass("Patient Portal Login | Path: Admin Portal Access URL | Patient: " + Patient_Email + " | Portal header visible | Result: PASS");

	}

	if(Status.contains("yopmail_login")){

		System.out.println();
		System.out.println("Login Path : Yopmail credential setup");
		System.out.println("Action     : Sign in with configured credentials.");
		Report_Listen.log_print_in_report().info("Login Path: Yopmail credential setup | Patient: " + Patient_Email + " | Action: Sign in with configured credentials");

		WebElement Login_Title = p.Portal_Login_Title();
		WebElement Email_Field = p.Portal_Email();
		WebElement Password_Field = p.Portal_Password();

		Email_Field.clear();
		Email_Field.sendKeys(Patient_Email);
		Password_Field.clear();
		Password_Field.sendKeys(Patient_Password);

		WebElement Login_Button = p.Portal_Continue_Button();
		rp.movetoelement(Login_Button);
		Login_Button.click();

		System.out.println();
		System.out.println("Action : Configured credentials submitted.");
		Report_Listen.log_print_in_report().info("Patient Portal sign-in submitted after Yopmail setup | Patient: " + Patient_Email);

		rp.wait_for_invisibilty_of_theElement(Login_Title);
		p.Header_Tab();

		System.out.println();
		System.out.println("Patient Portal Login | Path: Yopmail credential setup | Patient: " + Patient_Name + " | Result: PASS");
		Report_Listen.log_print_in_report().pass("Patient Portal Login | Path: Yopmail credential setup | Patient: " + Patient_Email + " | Portal header visible | Result: PASS");
        }
	
	   

}
   
   
      @Test(dataProvider="Storefront_Product_Data", dataProviderClass=Frontend_Store_Front.class)
      public void swap_treatment(TreeMap<String,String> Patient_Data, TreeMap<String,String> Product_Data) throws Exception{
    	
       Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
   	   Repeat rp = new Repeat(d);

   	   String Patient_Name = Patient_Data.get("First Name") + " " + Patient_Data.get("Last Name");
   	   String Patient_Email = Patient_Data.get("Email");
   	   String Product_Name = Product_Data.get("Product Name");

   	   System.out.println();
   	   System.out.println("---------- SWAP TREATMENT ----------");
   	   System.out.println("Patient : " + Patient_Name);
   	   System.out.println("Email   : " + Patient_Email);
   	   System.out.println("Product : " + Product_Name);
   	   Report_Listen.log_print_in_report().info("Starting Swap Treatment | Patient: " + Patient_Name + " | Email: " + Patient_Email + " | Product: " + Product_Name);
    	
       Patient_portal_header_menu_navigator("Treatments", Patient_Data, Product_Data);
       WebElement Completed_Treatment_Section = p.Completed_Treatment_section();
       rp.movetoelement(Completed_Treatment_Section);
       System.out.println();
       System.out.println("Action : Treatments page opened. Completed Treatments section in view.");
       Report_Listen.log_print_in_report().info("Swap Treatment | Treatments page opened | Patient: " + Patient_Name);
       Boolean Loader_visilibility = rp.check_element_visibility(p.Loaders(), 2);
       
       if(Loader_visilibility==true){
    	   
    	   List<WebElement> loader= p.Loaders();
    	   
    	   if(!loader.isEmpty()) {
    	   rp.wait_for_invisibilty_of_theElement(loader);
    	   System.out.println("Action : Treatment cards loader finished.");
    	   Report_Listen.log_print_in_report().info("Swap Treatment | Treatment cards loader finished");}
       }
       List<WebElement> Active_TreatmentCards = p.Active_Treatment_Cards();
       int Active_TreatmentCards_Count = Active_TreatmentCards.size();
       System.out.println();
       System.out.println("Active Treatment Cards : " + Active_TreatmentCards_Count);
       Report_Listen.log_print_in_report().info("Swap Treatment | Active treatment cards found: " + Active_TreatmentCards_Count);
       
       for(WebElement Active_TreatmentCard:Active_TreatmentCards ){
    	    
    	   WebElement Button = Active_TreatmentCard.findElement(By.xpath(".//button"));
    	   rp.wait_for_theElement(Button);
    	   rp.movetoelement(Button);
    	   String Button_Text = Button.getText().trim();
    	   Button.click();
    	   System.out.println();
    	   System.out.println("Action : '" + Button_Text + "' clicked on an active treatment card.");
    	   Report_Listen.log_print_in_report().info("Swap Treatment | Treatment card button clicked: " + Button_Text);
    	   
    	   Boolean SwapTreatment_Button_Visibilty=rp.check_element_visibility(p.Swap_treatment_button, 8);
    	   
    	   if(SwapTreatment_Button_Visibilty==true){
    		   
    		   WebElement Swap_Button = p.Swap_treatment_button;
    		   rp.movetoelement(Swap_Button);
    		   Swap_Button.click();
    		   System.out.println("Result : Swap Treatment button clicked.");
    		   Report_Listen.log_print_in_report().pass("Swap Treatment | Swap Treatment button clicked | Patient: " + Patient_Name + " | Result: PASS");
    		   
    	   }
    	   
    	WebElement popupForm = p.Popup_Form();   
    	WebElement Desired_Product_Dropdown_Field =   popupForm.findElement(By.xpath(".//div[contains(@class,'ant-select-single ant-select-show-arrow ant-select-show-search')]"));
    	Boolean Swap_Question_Radio_Group_Visibility = rp.check_element_visibility(p.Swap_Question_Radio_Group, 10);
    	Assert.assertTrue(Swap_Question_Radio_Group_Visibility == true, "Swap Treatment form questions did not load.");
    	WebElement Radio_button_section =   popupForm.findElement(By.xpath(".//div[contains(@role,'radiogroup')]"));
    	List<WebElement> Radio_options = Radio_button_section.findElements(By.xpath(".//label"));
    	List<WebElement> TextAreas = popupForm.findElements(By.xpath(".//textarea"));
    	WebElement Submit_Button =p.Submit_Button();

    	String Swap_Desired_Product = Product_Data.get("Swap Desired Product");
    	String Swap_Reason = Product_Data.get("Swap Reason");
    	String Swap_Treatment_Effectiveness = Product_Data.get("Swap Treatment Effectiveness");
    	String Swap_Side_Effects = Product_Data.get("Swap Side Effects");
    	String Swap_Health_Changes = Product_Data.get("Swap Health Changes");

    	rp.movetoelement(Desired_Product_Dropdown_Field);
    	Desired_Product_Dropdown_Field.click();
    	List<WebElement> Desired_Product_Options = p.Intake_Dropdown_Options();

    	for(WebElement Desired_Product_Option : Desired_Product_Options){

    		String Desired_Product_Option_Text = Desired_Product_Option.getText().trim();

    		if(Desired_Product_Option_Text.contains(Swap_Desired_Product)){

    			Boolean Desired_Product_Option_Visibility = rp.check_element_visibility(Desired_Product_Option, 5);
    			Assert.assertTrue(Desired_Product_Option_Visibility == true, "Desired product option is not visible: " + Swap_Desired_Product);
    			rp.movetoelement(Desired_Product_Option);
    			Desired_Product_Option.click();
    			break;
    		}
    	}

    	String Selected_Desired_Product = Desired_Product_Dropdown_Field.getText().trim();

    	if(Selected_Desired_Product.contains(Swap_Desired_Product)){

    		System.out.println();
    		System.out.println("Action : Desired product selected: " + Selected_Desired_Product);
    		Report_Listen.log_print_in_report().info("Swap Treatment | Desired product selected: " + Selected_Desired_Product);
    	}
    	else{

    		System.out.println();
    		System.out.println("Expected : " + Swap_Desired_Product);
    		System.out.println("Actual   : " + Selected_Desired_Product);
    		System.out.println("Result   : FAIL");
    		Report_Listen.log_print_in_report().fail("Swap Treatment | Desired product not selected | Expected: " + Swap_Desired_Product + " | Actual: " + Selected_Desired_Product);
    		Assert.fail("Desired product not selected | Expected: " + Swap_Desired_Product + " | Actual: " + Selected_Desired_Product);
    	}

    	WebElement Swap_Reason_Field = TextAreas.get(0);
    	Boolean Swap_Reason_Field_Visibility = rp.check_element_visibility(Swap_Reason_Field, 5);
    	Assert.assertTrue(Swap_Reason_Field_Visibility == true, "Swap reason field is not visible.");
    	rp.movetoelement(Swap_Reason_Field);
    	Swap_Reason_Field.sendKeys(Swap_Reason);
    	System.out.println("Action : Reason for the change entered.");
    	Report_Listen.log_print_in_report().info("Swap Treatment | Reason entered: " + Swap_Reason);

    	for(WebElement Radio_option : Radio_options){

    		String Radio_option_Text = Radio_option.getText().trim();

    		if(Radio_option_Text.equals(Swap_Treatment_Effectiveness)){

    			rp.movetoelement(Radio_option);
    			Radio_option.click();
    			System.out.println("Action : How well the current treatment worked: " + Radio_option_Text);
    			Report_Listen.log_print_in_report().info("Swap Treatment | How well the current treatment worked: " + Radio_option_Text);
    			break;
    		}
    	}

    	WebElement Side_Effects_Field = TextAreas.get(1);
    	Boolean Side_Effects_Field_Visibility = rp.check_element_visibility(Side_Effects_Field, 5);
    	Assert.assertTrue(Side_Effects_Field_Visibility == true, "Side effects field is not visible.");
    	rp.movetoelement(Side_Effects_Field);
    	Side_Effects_Field.sendKeys(Swap_Side_Effects);
    	System.out.println("Action : Side effects entered.");
    	Report_Listen.log_print_in_report().info("Swap Treatment | Side effects entered: " + Swap_Side_Effects);

    	WebElement Health_Changes_Field = TextAreas.get(2);
    	Boolean Health_Changes_Field_Visibility = rp.check_element_visibility(Health_Changes_Field, 5);
    	Assert.assertTrue(Health_Changes_Field_Visibility == true, "Health changes field is not visible.");
    	rp.movetoelement(Health_Changes_Field);
    	Health_Changes_Field.sendKeys(Swap_Health_Changes);
    	System.out.println("Action : Health changes entered.");
    	Report_Listen.log_print_in_report().info("Swap Treatment | Health changes entered: " + Swap_Health_Changes);

    	rp.movetoelement(Submit_Button);
    	Submit_Button.click();
    	rp.wait_for_invisibilty_of_theElement(popupForm);

    	System.out.println();
    	System.out.println("Result : Swap request submitted. Swap Treatment form closed.");
    	Report_Listen.log_print_in_report().pass("Swap Treatment | Swap request submitted | Patient: " + Patient_Name + " | From: " + Product_Name + " | To: " + Swap_Desired_Product + " | Result: PASS");
    	   
       }
       System.out.println();
       System.out.println("Result : Swap Treatment flow completed.");
       Report_Listen.log_print_in_report().info("Swap Treatment | Flow completed | Patient: " + Patient_Name);
       
       
       
       
       
       }

   
   @Test(dataProvider="Storefront_Product_Data", dataProviderClass=Frontend_Store_Front.class)
   public void Video_Visit_Check(TreeMap<String,String> Patient_Data, TreeMap<String,String> Product_Data) throws Exception{

    String Checkout_Only_Value = Product_Data.get("Checkout Only");
    Boolean Checkout_Only = Boolean.parseBoolean(Checkout_Only_Value);

    if(Checkout_Only == true){

        String Skipped_Product_Name = Product_Data.get("Product Name");
        String Skip_Message = "Video Visit Check | Product: " + Skipped_Product_Name + " | Result: SKIPPED | Reason: Checkout-only product";

        System.out.println();
        System.out.println(Skip_Message);
        Report_Listen.log_print_in_report().info(Skip_Message);

        }
    else{

        Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
        Treatment_Module_Locaters pp = new Treatment_Module_Locaters(d);
        Product_Module_Locaters Product_p = new Product_Module_Locaters(d);
        Repeat rp = new Repeat(d);
        Doctor_network Dr_Network = new Doctor_network();
        Treatment_Module Treatment = new Treatment_Module();
        Treatment.d = d;
        Treatment.Target_url = Target_url;

        String First_Name = Patient_Data.get("First Name");
        String Last_Name = Patient_Data.get("Last Name");
        String Patient_Name = First_Name + " " + Last_Name;
        String Residential_State = Patient_Data.get("Residential State");
        String Product_Name = Product_Data.get("Product Name");
        String Treatment_Variant = Product_Data.get("Treatment Variant");
        String Doctor_Name = Patient_Data.get("Doctor Name");
        String Network = "Beluga Health";
        String Event = "Patient schedules video visit";
        String Target_Endpoint = "My Beluga ( Ayan )";

        System.out.println();
        System.out.println("============================================================");
        System.out.println("                     VIDEO VISIT CHECK");
        System.out.println("============================================================");
        System.out.println("Patient          : " + Patient_Name);
        System.out.println("State            : " + Residential_State);
        System.out.println("Product          : " + Product_Name + " | Variant: " + Treatment_Variant);
        System.out.println("Doctor           : " + Doctor_Name);

        Report_Listen.log_print_in_report().info("Starting Video Visit Check | Patient: " + Patient_Name + " | State: " + Residential_State + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant);

        List<WebElement> Rows = Treatment.Treatment_Module_Accessor();

        Main_row_loop:
        for(WebElement Row : Rows){

            List<WebElement> Text_Cells = pp.Treatment_Row_Text_Cells(Row);
            String Row_Text = Row.getText().replaceAll("\\s+", " ").trim();

            for(WebElement Text_Cell : Text_Cells){

                String Cell_Text = Text_Cell.getText().replaceAll("\\s+", " ").trim();

                if(Cell_Text.equalsIgnoreCase(Patient_Name) && Row_Text.contains(Product_Name)){

                    WebElement View_Button = pp.Row_View_Button(Row);
                    rp.movetoelement(View_Button);
                    View_Button.click();

                    break Main_row_loop;

                }
                else{

                    WebElement Patient_Search = Product_p.Search();
                    Patient_Search.clear();
                    Patient_Search.sendKeys(Patient_Name);
                    Thread.sleep(1990);

                    List<WebElement> Filtered_Rows = pp.Rows();

                    for(WebElement Filtered_Row : Filtered_Rows){

                        List<WebElement> Filtered_Text_Cells = pp.Treatment_Row_Text_Cells(Filtered_Row);
                        String Filtered_Row_Text = Filtered_Row.getText().replaceAll("\\s+", " ").trim();

                        for(WebElement Filtered_Text_Cell : Filtered_Text_Cells){

                            String Filtered_Cell_Text = Filtered_Text_Cell.getText().replaceAll("\\s+", " ").trim();

                            if(Filtered_Cell_Text.equalsIgnoreCase(Patient_Name) && Filtered_Row_Text.contains(Product_Name)){

                                WebElement View_Button = pp.Row_View_Button(Filtered_Row);
                                rp.movetoelement(View_Button);
                                View_Button.click();

                                break Main_row_loop;

                            }

                        }

                    }

                    break Main_row_loop;

                }

            }

        }

        WebElement Details_Title = pp.Admin_Patient_Details_Title();
        String Actual_Details_Title = Details_Title.getText().trim();
        Assert.assertEquals(Actual_Details_Title, "Patient Details", "Admin order of the video visit treatment not opened | Patient: " + Patient_Name + " | Product: " + Product_Name);

        List<WebElement> Loaded_Patient_Details_Rows = pp.Admin_Patient_Details_Rows();
        Boolean Loaded_Patient_Details_Rows_Visibility = rp.check_element_visibility(Loaded_Patient_Details_Rows, 10);
        Assert.assertTrue(Loaded_Patient_Details_Rows_Visibility == true, "Patient Details rows did not load.");
        List<WebElement> Treatment_Details_Cards = pp.Treatment_Details_cards();
        Boolean Treatment_Details_Cards_Visibility = rp.check_element_visibility(Treatment_Details_Cards, 10);
        Assert.assertTrue(Treatment_Details_Cards_Visibility == true, "Treatment details cards did not load.");
        WebElement Patient_Details_Card = Treatment_Details_Cards.get(0);
        Boolean Patient_Details_Card_Visibility = rp.check_element_visibility(Patient_Details_Card, 10);
        Assert.assertTrue(Patient_Details_Card_Visibility == true, "Patient Details card is not visible.");
        List<WebElement> Patient_Details_Rows = pp.Admin_Patient_Details_Rows(Patient_Details_Card);
        Boolean Patient_Details_Rows_Visibility = rp.check_element_visibility(Patient_Details_Rows, 10);
        Assert.assertTrue(Patient_Details_Rows_Visibility == true, "Patient Details card rows did not load.");

        String Patient_Details_Text = Patient_Details_Card.getText();

        if(Patient_Details_Text.contains("Master ID") == false){

            System.out.println();
            System.out.println("Action : Master ID not shown yet. Refreshing the order every 10 seconds (up to the 5-minute Case Creation Delay) until the case appears.");
            Report_Listen.log_print_in_report().info("Case not created yet | Refreshing the order every 10 seconds, up to 5 minutes (Case Creation Delay) | Patient: " + Patient_Name);

            Case_Watch_Loop:
            for(int Watch_Count = 1; Watch_Count <= 30; Watch_Count++){

                Thread.sleep(10000);
                d.navigate().refresh();
                List<WebElement> Watch_Patient_Details_Rows = pp.Admin_Patient_Details_Rows();
                Boolean Watch_Patient_Details_Rows_Visibility = rp.check_element_visibility(Watch_Patient_Details_Rows, 10);
                Assert.assertTrue(Watch_Patient_Details_Rows_Visibility == true, "Patient Details rows did not load.");
                List<WebElement> Watch_Treatment_Details_Cards = pp.Treatment_Details_cards();
                Boolean Watch_Treatment_Details_Cards_Visibility = rp.check_element_visibility(Watch_Treatment_Details_Cards, 10);
                Assert.assertTrue(Watch_Treatment_Details_Cards_Visibility == true, "Treatment details cards did not load.");
                WebElement Watch_Patient_Details_Card = Watch_Treatment_Details_Cards.get(0);
                Boolean Watch_Patient_Details_Card_Visibility = rp.check_element_visibility(Watch_Patient_Details_Card, 10);
                Assert.assertTrue(Watch_Patient_Details_Card_Visibility == true, "Patient Details card is not visible.");
                String Watch_Patient_Details_Text = Watch_Patient_Details_Card.getText();

                if(Watch_Patient_Details_Text.contains("Master ID") == true){

                    System.out.println("Result : Master ID shown on check " + Watch_Count + " of 30.");
                    Report_Listen.log_print_in_report().pass("Case created | Master ID shown on check " + Watch_Count + " of 30 | Patient: " + Patient_Name);
                    break Case_Watch_Loop;

                }

                System.out.println("Action : Master ID not shown yet (check " + Watch_Count + " of 30). Checking again in 10 seconds.");

            }

            Loaded_Patient_Details_Rows = pp.Admin_Patient_Details_Rows();
            Loaded_Patient_Details_Rows_Visibility = rp.check_element_visibility(Loaded_Patient_Details_Rows, 10);
            Assert.assertTrue(Loaded_Patient_Details_Rows_Visibility == true, "Patient Details rows did not load.");
            Treatment_Details_Cards = pp.Treatment_Details_cards();
            Treatment_Details_Cards_Visibility = rp.check_element_visibility(Treatment_Details_Cards, 10);
            Assert.assertTrue(Treatment_Details_Cards_Visibility == true, "Treatment details cards did not load.");
            Patient_Details_Card = Treatment_Details_Cards.get(0);
            Patient_Details_Card_Visibility = rp.check_element_visibility(Patient_Details_Card, 10);
            Assert.assertTrue(Patient_Details_Card_Visibility == true, "Patient Details card is not visible.");
            Patient_Details_Rows = pp.Admin_Patient_Details_Rows(Patient_Details_Card);
            Patient_Details_Rows_Visibility = rp.check_element_visibility(Patient_Details_Rows, 10);
            Assert.assertTrue(Patient_Details_Rows_Visibility == true, "Patient Details card rows did not load.");

        }

        String Order_Status = "";
        String Master_ID = "";

        for(WebElement Patient_Details_Row : Patient_Details_Rows){

            WebElement Patient_Details_Label = pp.Admin_Patient_Details_Label(Patient_Details_Row);
            String Label_text = Patient_Details_Label.getText().trim();

            if(Label_text.equals("Status")){

                WebElement Value = pp.Admin_Patient_Details_Value(Patient_Details_Row);
                Order_Status = Value.getText().trim();

            }

            if(Label_text.equals("Master ID")){

                WebElement Case_Value = pp.Admin_Patient_Details_Value(Patient_Details_Row);
                Master_ID = Case_Value.getText().trim();

            }

        }

        System.out.println();
        System.out.println("Order Status : " + Order_Status);
        System.out.println("Master ID    : " + Master_ID);
        Report_Listen.log_print_in_report().info("Video Visit Check | Order status: " + Order_Status + " | Master ID: " + Master_ID + " | Patient: " + Patient_Name);

        Patient_portal_header_menu_navigator("Treatments", Patient_Data, Product_Data);
        String Portal_Treatments_URL = d.getCurrentUrl();

        System.out.println();
        System.out.println("---------- VIDEO VISIT BEFORE BOOKING ----------");
        System.out.println("Expected : Schedule Visit on the incomplete treatment card");

        Boolean Treatments_Page_Visibility = rp.check_element_visibility(p.Incomplete_Treatments_Header, 30);
        Assert.assertTrue(Treatments_Page_Visibility == true, "Patient Portal Treatments page did not load | Patient: " + Patient_Name);
        WebElement Incomplete_Treatments_Section = p.Incomplete_Treatments_Header();
        rp.movetoelement(Incomplete_Treatments_Section);
        p.Treatment_Summary_Loader();
        Boolean Incomplete_Treatment_Visibility = rp.check_element_visibility(p.Incomplete_Treatment_Desktop_Sections, 5);
        Assert.assertTrue(Incomplete_Treatment_Visibility == true, "No incomplete treatment shown, so no video visit | Patient: " + Patient_Name + " | Product: " + Product_Name);
        List<WebElement> Incomplete_Treatment_Cards = p.Incomplete_Treatment_Cards();
        Boolean Incomplete_Treatment_Cards_Visibility = rp.check_element_visibility(Incomplete_Treatment_Cards, 10);
        Assert.assertTrue(Incomplete_Treatment_Cards_Visibility == true, "Incomplete treatment cards did not load | Patient: " + Patient_Name);

        Schedule_Visit_Card:{

            for(WebElement Incomplete_Treatment_Card : Incomplete_Treatment_Cards){

                String Card_Text = Incomplete_Treatment_Card.getText().trim();

                if(Card_Text.contains(Product_Name) && Card_Text.contains(Treatment_Variant)){

                    String Card_Summary = Card_Text.replaceAll("\\s+", " ");

                    if(Card_Text.contains("Schedule Visit") == true){

                        System.out.println("Actual   : Schedule Visit shown | Card: " + Card_Summary);
                        System.out.println("Result   : PASS");
                        Report_Listen.log_print_in_report().pass("Video visit before booking | Schedule Visit shown | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Result: PASS");
                        break Schedule_Visit_Card;

                    }
                    else{

                        System.out.println("Actual   : " + Card_Summary);
                        System.out.println("Result   : FAIL");
                        Report_Listen.log_print_in_report().fail("Video visit before booking | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Reason: Schedule Visit not shown | Card: " + Card_Summary);
                        Assert.fail("Schedule Visit not shown on the incomplete treatment card | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Card: " + Card_Summary);

                    }

                }

            }

            System.out.println("Result   : FAIL | Reason: No incomplete treatment card for the product.");
            Report_Listen.log_print_in_report().fail("Video visit before booking | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | Reason: No incomplete treatment card for the product");
            Assert.fail("No incomplete treatment card for the video visit product | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant);

        }

        String Payload_Doctor_Name = Dr_Network.Webhook_Event_Trigger(Network, Event, Target_Endpoint, Master_ID, Patient_Name, Doctor_Name, d);

        System.out.println();
        System.out.println("Action : Patient schedules video visit (BOOKING_CREATED) sent | Master ID: " + Master_ID + " | docName: " + Payload_Doctor_Name);
        Report_Listen.log_print_in_report().info("Video visit booked from the simulator | Event: " + Event + " | Master ID: " + Master_ID + " | docName: " + Payload_Doctor_Name + " | Patient: " + Patient_Name);

        d.navigate().to(Portal_Treatments_URL);

        System.out.println();
        System.out.println("---------- VIDEO VISIT AFTER BOOKING ----------");
        System.out.println("Expected : Join Visit and Reschedule on the incomplete treatment card");

        Booked_Visit_Check:{

            for(int Watch_Count = 1; Watch_Count <= 6; Watch_Count++){

                Boolean Booked_Treatments_Page_Visibility = rp.check_element_visibility(p.Incomplete_Treatments_Header, 30);
                Assert.assertTrue(Booked_Treatments_Page_Visibility == true, "Patient Portal Treatments page did not load after the booking | Patient: " + Patient_Name);
                WebElement Booked_Treatments_Section = p.Incomplete_Treatments_Header();
                rp.movetoelement(Booked_Treatments_Section);
                p.Treatment_Summary_Loader();
                Boolean Booked_Treatment_Visibility = rp.check_element_visibility(p.Incomplete_Treatment_Desktop_Sections, 5);
                Assert.assertTrue(Booked_Treatment_Visibility == true, "No incomplete treatment shown after the booking | Patient: " + Patient_Name + " | Product: " + Product_Name);
                List<WebElement> Booked_Treatment_Cards = p.Incomplete_Treatment_Cards();
                Boolean Booked_Treatment_Cards_Visibility = rp.check_element_visibility(Booked_Treatment_Cards, 10);
                Assert.assertTrue(Booked_Treatment_Cards_Visibility == true, "Incomplete treatment cards did not load after the booking | Patient: " + Patient_Name);

                for(WebElement Booked_Treatment_Card : Booked_Treatment_Cards){

                    String Booked_Card_Text = Booked_Treatment_Card.getText().trim();

                    if(Booked_Card_Text.contains(Product_Name) && Booked_Card_Text.contains(Treatment_Variant)){

                        String Booked_Card_Summary = Booked_Card_Text.replaceAll("\\s+", " ");

                        if(Booked_Card_Text.contains("Join Visit") && Booked_Card_Text.contains("Reschedule")){

                            System.out.println("Actual   : Join Visit and Reschedule shown on check " + Watch_Count + " of 6 | Card: " + Booked_Card_Summary);
                            System.out.println("Result   : PASS");
                            Report_Listen.log_print_in_report().pass("Video visit after booking | Join Visit and Reschedule shown | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Master ID: " + Master_ID + " | Result: PASS");
                            break Booked_Visit_Check;

                        }

                        System.out.println("Action : Booking not shown yet (check " + Watch_Count + " of 6) | Card: " + Booked_Card_Summary);

                    }

                }

                Thread.sleep(10000);
                d.navigate().refresh();

            }

            System.out.println("Actual   : Join Visit and Reschedule not shown after 6 checks.");
            System.out.println("Result   : FAIL");
            Report_Listen.log_print_in_report().fail("Video visit after booking | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Master ID: " + Master_ID + " | Reason: Join Visit and Reschedule not shown after 6 checks");
            Assert.fail("Join Visit and Reschedule not shown after the booking | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Master ID: " + Master_ID);

        }

    }

}


   @Test(dataProvider="Patient_Profile_Edit_Data", dataProviderClass=Frontend_Store_Front.class)
   public void Patient_Profile_details_Edit(TreeMap<String,String> Patient_Data, TreeMap<String,String> Edit_Patient_Data) throws Exception{

	   Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
	   Repeat rp = new Repeat(d);

	   String Patient_Name = Patient_Data.get("First Name") + " " + Patient_Data.get("Last Name");
	   String Patient_Email = Patient_Data.get("Email");
	   String Edit_First_Name = Edit_Patient_Data.get("First Name");
	   String Edit_Middle_Name = Edit_Patient_Data.get("Middle Name");
	   String Edit_Last_Name = Edit_Patient_Data.get("Last Name");
	   String Edit_Phone_Number = Edit_Patient_Data.get("Phone Number");


		Patient_portal_header_menu_navigator("My Profile", Patient_Data, Edit_Patient_Data);
		WebElement Personal_Information_Sections = p.Profile_Personal_Information_Section();
		rp.movetoelement(Personal_Information_Sections);

		List<WebElement> Inputs = Personal_Information_Sections.findElements(By.xpath(".//input"));
		rp.check_element_visibility(Inputs, 8);
		WebElement FirstName =Inputs.get(0);
		WebElement MiddleName =Inputs.get(1);
		WebElement LastName =Inputs.get(2);
		WebElement PhNum =Inputs.get(4);

		System.out.println();
		System.out.println("---------- PATIENT PROFILE EDIT ----------");
		System.out.println("Patient : " + Patient_Name);
		System.out.println("Email   : " + Patient_Email);
		Report_Listen.log_print_in_report().info("Starting Patient Profile Edit | Patient: " + Patient_Name + " | Email: " + Patient_Email);

		rp.movetoelement(FirstName);
		FirstName.click();
		FirstName.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		FirstName.sendKeys(Edit_First_Name);
		String Actual_First_Name = FirstName.getDomProperty("value");
		System.out.println();
		System.out.println("First Name | Expected: " + Edit_First_Name + " | Actual: " + Actual_First_Name);
		Assert.assertEquals(Actual_First_Name, Edit_First_Name, "First Name mismatch.");

		rp.movetoelement(MiddleName);
		MiddleName.click();
		MiddleName.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		MiddleName.sendKeys(Edit_Middle_Name);
		String Actual_Middle_Name = MiddleName.getDomProperty("value");
		System.out.println();
		System.out.println("Middle Name | Expected: " + Edit_Middle_Name + " | Actual: " + Actual_Middle_Name);
		Assert.assertEquals(Actual_Middle_Name, Edit_Middle_Name, "Middle Name mismatch.");

		rp.movetoelement(LastName);
		LastName.click();
		LastName.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		LastName.sendKeys(Edit_Last_Name);
		String Actual_Last_Name = LastName.getDomProperty("value");
		System.out.println();
		System.out.println("Last Name | Expected: " + Edit_Last_Name + " | Actual: " + Actual_Last_Name);
		Assert.assertEquals(Actual_Last_Name, Edit_Last_Name, "Last Name mismatch.");

		rp.movetoelement(PhNum);
		PhNum.click();
		PhNum.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		PhNum.sendKeys(Edit_Phone_Number);
		String Actual_Phone_Number = PhNum.getDomProperty("value").replaceAll("\\D", "");
		System.out.println();
		System.out.println("Phone Number | Expected: " + Edit_Phone_Number + " | Actual: " + Actual_Phone_Number);
		Assert.assertEquals(Actual_Phone_Number, Edit_Phone_Number, "Phone Number mismatch.");

		Report_Listen.log_print_in_report().pass("Patient Profile fields entered | First Name: " + Actual_First_Name + " | Middle Name: " + Actual_Middle_Name + " | Last Name: " + Actual_Last_Name + " | Phone Number: " + Actual_Phone_Number);

		WebElement Save_Button = p.Profile_Save_Button();
		rp.movetoelement(Save_Button);
		Save_Button.click();

		WebElement Success_Toast = p.Portal_Success_Toast;
		Boolean Toast_Visible = rp.check_element_visibility(Success_Toast, 10);
		Assert.assertTrue(Toast_Visible, "Profile update success notification was not displayed within 10 seconds.");

		WebElement Toast_Title_Element = Success_Toast.findElement(By.xpath(".//div[contains(@class,'ant-notification-notice-title')]"));
		WebElement Toast_Description_Element = Success_Toast.findElement(By.xpath(".//div[contains(@class,'ant-notification-notice-description')]"));
		String Toast_Title = Toast_Title_Element.getText().trim();
		String Toast_Description = Toast_Description_Element.getText().trim();
		System.out.println();
		System.out.println("---------- PROFILE UPDATE TOAST ----------");
		System.out.println("Title       : " + Toast_Title);
		System.out.println("Description : " + Toast_Description);
		Assert.assertEquals(Toast_Title, "Action Successful", "Profile update notification title mismatch.");
		Report_Listen.log_print_in_report().pass("Patient Profile saved | Notification: " + Toast_Title + " | " + Toast_Description);

		d.navigate().refresh();
		WebElement Saved_Personal_Information_Section = p.Profile_Personal_Information_Section();
		rp.movetoelement(Saved_Personal_Information_Section);
		Thread.sleep(2000);

		List<WebElement> Saved_Inputs = Saved_Personal_Information_Section.findElements(By.xpath(".//input"));
		rp.check_element_visibility(Saved_Inputs, 8);
		WebElement Saved_FirstName = Saved_Inputs.get(0);
		WebElement Saved_MiddleName = Saved_Inputs.get(1);
		WebElement Saved_LastName = Saved_Inputs.get(2);
		WebElement Saved_PhNum = Saved_Inputs.get(4);
		String Saved_First_Name = Saved_FirstName.getDomProperty("value");
		String Saved_Middle_Name = Saved_MiddleName.getDomProperty("value");
		String Saved_Last_Name = Saved_LastName.getDomProperty("value");
		String Saved_Phone_Number = Saved_PhNum.getDomProperty("value").replaceAll("\\D", "");

		System.out.println();
		System.out.println("---------- PATIENT PROFILE AFTER RELOAD ----------");
		System.out.println("First Name   | Expected: " + Edit_First_Name + " | Actual: " + Saved_First_Name);
		System.out.println("Middle Name  | Expected: " + Edit_Middle_Name + " | Actual: " + Saved_Middle_Name);
		System.out.println("Last Name    | Expected: " + Edit_Last_Name + " | Actual: " + Saved_Last_Name);
		System.out.println("Phone Number | Expected: " + Edit_Phone_Number + " | Actual: " + Saved_Phone_Number);
		Assert.assertEquals(Saved_First_Name, Edit_First_Name, "Saved First Name mismatch after reload.");
		Assert.assertEquals(Saved_Middle_Name, Edit_Middle_Name, "Saved Middle Name mismatch after reload.");
		Assert.assertEquals(Saved_Last_Name, Edit_Last_Name, "Saved Last Name mismatch after reload.");
		Assert.assertEquals(Saved_Phone_Number, Edit_Phone_Number, "Saved Phone Number mismatch after reload.");
		Report_Listen.log_print_in_report().pass("Patient Profile edit persisted after reload | Patient: " + Patient_Email + " | Name: " + Saved_First_Name + " " + Saved_Middle_Name + " " + Saved_Last_Name + " | Phone Number: " + Saved_Phone_Number);

		Doctor_network Dr_Network = new Doctor_network();
		Dr_Network.Beluga_Visit_Edited_Patient_Check(Patient_Data, Edit_Patient_Data, d);
   }

   
   public void Patient_portal_header_menu_navigator(String Option, TreeMap<String,String> Patient_Data, TreeMap<String,String> Product_Data) throws Exception{

	Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
	Repeat rp = new Repeat(d);
	
	
	
	
	Patient_Portal_Login(Patient_Data, Product_Data);
	List<WebElement> Menu_Options = p.Patient_Portal_Header_Menu_Options();

	System.out.println();
	System.out.println("---------- PATIENT PORTAL MENU ----------");
	System.out.println("Expected : " + Option);
	
	for(WebElement Menu_Option : Menu_Options){
		
		String Menu_Name = Menu_Option.getText().trim();
		
		String Option_Text = Option.trim();
		if(Menu_Name.equalsIgnoreCase(Option_Text)){
			Boolean Menu_Visible = rp.check_element_visibility(Menu_Option, 5);
			if(Menu_Visible){
				rp.movetoelement(Menu_Option);
				Menu_Option.click();
				System.out.println();
				System.out.println("Actual   : " + Menu_Name);
				System.out.println("Result   : PASS");
				Report_Listen.log_print_in_report().pass("Patient Portal menu | Expected: " + Option + " | Actual: " + Menu_Name + " | Result: PASS");
				return;
			}
		}
	}
	
	System.out.println("Result : FAIL | Reason: Requested menu is unavailable: " + Option);
	Report_Listen.log_print_in_report().fail("Patient Portal menu is unavailable: " + Option);
	throw new IllegalStateException("Patient Portal menu is unavailable: " + Option);
	  }


   
   
   
     @Test(dataProvider="Storefront_Product_Data", dataProviderClass=Frontend_Store_Front.class)
     public void Intake_form_filling(TreeMap<String,String> Patient_Data, TreeMap<String,String> Product_Data) throws Exception{

    String Checkout_Only_Value = Product_Data.get("Checkout Only");
    Boolean Checkout_Only = Boolean.parseBoolean(Checkout_Only_Value);

    if(Checkout_Only == true){

        String Skip_Message = "Patient Intake and ID Verification | Product: " + Product_Data.get("Product Name") + " | Result: SKIPPED | Reason: Checkout-only product";

        System.out.println();
        System.out.println(Skip_Message);
        Report_Listen.log_print_in_report().info(Skip_Message);

    }
    else{

        Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
        Repeat rp = new Repeat(d);

        String Product_Name = Product_Data.get("Product Name");
        String Treatment_Variant = Product_Data.get("Treatment Variant");
        String Patient_Name = Patient_Data.get("First Name") + " " + Patient_Data.get("Last Name");
        String Button_XPath = ".//div[contains(@class,'desktopIncomplete')]//button";
        String Proceed_To_Checkout_Directly_Value = Product_Data.get("Proceed to Checkout Directly");
        Boolean Proceed_To_Checkout_Directly = Boolean.parseBoolean(Proceed_To_Checkout_Directly_Value);

        Patient_portal_header_menu_navigator("Treatments", Patient_Data, Product_Data);

        System.out.println();
        System.out.println("---------------- PATIENT INTAKE AND ID VERIFICATION ----------------");
        System.out.println("Patient : " + Patient_Name);
        System.out.println("Product : " + Product_Name + " | Variant: " + Treatment_Variant);
        Report_Listen.log_print_in_report().info("Starting Patient Intake and ID Verification | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant);

        if(Proceed_To_Checkout_Directly == false){

            System.out.println();
            System.out.println("Intake Path : Storefront assessment | Checking the treatment card for a pending Intake. A product added after the first one in a multi-product cart gets no storefront assessment.");
            Report_Listen.log_print_in_report().info("Intake Path: Storefront assessment | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Checking the treatment card for a pending Intake.");

        }

        if(Proceed_To_Checkout_Directly == true){

            System.out.println();
            System.out.println("Intake Path : Patient Portal after direct checkout");
            Report_Listen.log_print_in_report().info("Intake Path: Patient Portal after direct checkout | Patient: " + Patient_Name + " | Product: " + Product_Name);

        }

        List<WebElement> Treatment_Cards = new ArrayList<WebElement>();

        try{

            Boolean Treatments_Page_Visibility = rp.check_element_visibility(p.Incomplete_Treatments_Header, 30);
            Assert.assertTrue(Treatments_Page_Visibility == true, "Patient Portal Treatments page did not load | Patient: " + Patient_Name);
            WebElement Incomplete_Treatments_Section = p.Incomplete_Treatments_Header();
            rp.movetoelement(Incomplete_Treatments_Section);
            p.Treatment_Summary_Loader();
            Boolean Incomplete_Treatment_Visibility = rp.check_element_visibility(p.Incomplete_Treatment_Desktop_Sections, 5);

            if(Incomplete_Treatment_Visibility == true){

                List<WebElement> Loaded_Treatment_Cards = p.Incomplete_Treatment_Cards();
                rp.wait_for_text_in_elements(Loaded_Treatment_Cards, "Progress:");
                List<WebElement> Refreshed_Treatment_Cards = p.Incomplete_Treatment_Cards();
                for(WebElement Refreshed_Treatment_Card : Refreshed_Treatment_Cards){
                    Treatment_Cards.add(Refreshed_Treatment_Card);
                }

            }
            else{

                System.out.println();
                System.out.println("Result : NOT PERFORMED | Reason: Incomplete treatments are unavailable.");
                Report_Listen.log_print_in_report().info("Patient Intake NOT PERFORMED | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | Reason: Incomplete treatments are unavailable.");

            }

        }
        catch(TimeoutException Unavailable_Treatments){

            System.out.println();
            System.out.println("Result : NOT PERFORMED | Reason: Incomplete treatments are unavailable.");
            Report_Listen.log_print_in_report().info("Patient Intake NOT PERFORMED | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | Reason: Incomplete treatments are unavailable.");

        }

        Treatment_Card_Loop:
        for(WebElement Treatment_Card : Treatment_Cards){

            String Treatment_Details = Treatment_Card.getText().trim();

            if(Treatment_Details.contains(Product_Name) && Treatment_Details.contains(Treatment_Variant)){

                List<WebElement> Start_Intake_Buttons = Treatment_Card.findElements(By.xpath(Button_XPath));

                for(WebElement Start_Intake_Button : Start_Intake_Buttons){

                    String Button_Text = Start_Intake_Button.getText().trim();

                    Boolean Start_Intake_Visible = rp.check_element_visibility(Start_Intake_Button, 5);

                    if(Start_Intake_Visible == true){

                        Boolean Start_Intake_Enabled = Start_Intake_Button.isEnabled();
                        if(Start_Intake_Enabled == true){

                            if(Button_Text.contains("Intake")){

                                if(Proceed_To_Checkout_Directly == false){

                                    String Intake_Not_Reflected = "Storefront intake not reflected on the portal card | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | The intake was filled on the storefront, but the card still shows Intake as pending.";

                                    System.out.println();
                                    System.out.println("Expected : Verify Identity (intake already filled on the storefront)");
                                    System.out.println("Actual   : " + Button_Text + " (intake still pending)");
                                    System.out.println("Result   : FAIL");

                                    Report_Listen.log_print_in_report().fail(Intake_Not_Reflected);

                                    Assert.fail(Intake_Not_Reflected);

                                }

                                rp.movetoelement(Start_Intake_Button);
                                Start_Intake_Button.click();

                                Report_Listen.log_print_in_report().info("Started Intake | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant);

                                Fill_Five_Page_Intake_Form(Patient_Data, Product_Data, d);

                                System.out.println();
                                System.out.println("Patient Intake | Product: " + Product_Name + " | Result: COMPLETED");
                                Report_Listen.log_print_in_report().pass("Patient Intake completed | Patient: " + Patient_Name + " | Product: " + Product_Name);
                        
                                Veirfy_Id_form_filling(Patient_Data, Product_Data, false);
                                break Treatment_Card_Loop;

                            }

                            if(Button_Text.contains("Verify Identity")){

                                System.out.println();
                                System.out.println("Patient Intake | Product: " + Product_Name + " | Result: ALREADY COMPLETED | Proceeding to ID Verification.");
                                Report_Listen.log_print_in_report().info("Patient Intake already completed | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | Proceeding to ID Verification.");

                                Veirfy_Id_form_filling(Patient_Data, Product_Data, false);

                                break Treatment_Card_Loop;

                            }

                        }

                    }

                }

            }

            int Treatment_Cards_Count = Treatment_Cards.size();
            WebElement Last_Treatment_Card = Treatment_Cards.get(Treatment_Cards_Count - 1);
            if(Treatment_Card.equals(Last_Treatment_Card)){

                System.out.println();
                System.out.println("Result : NOT PERFORMED | Reason: No usable Intake or Verify Identity button matches the requested product and variant.");
                Report_Listen.log_print_in_report().info("Patient Intake and ID Verification NOT PERFORMED | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | Reason: No usable matching Intake or Verify Identity button.");

            }

        }

    }

}

    
    
    
   
   public void Fill_Five_Page_Intake_Form(TreeMap<String,String> Patient_Data, TreeMap<String,String> Product_Data, WebDriver d) throws Exception{

    	Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
    	Repeat rp = new Repeat(d);

    	String Product_Name = Product_Data.get("Product Name");
    	String First_Name = Patient_Data.get("First Name");
    	String Last_Name = Patient_Data.get("Last Name");
    	String Patient_Email = Patient_Data.get("Email");
    	String Date_Of_Birth = Patient_Data.get("Date of Birth");
    	String Biological_Sex = Patient_Data.get("Biological Sex at Birth");
    	String Patient_Phone = Patient_Data.get("Phone");
    	String Intake_Reason = Product_Data.get("Intake Reason");
    	String Patient_Address = Patient_Data.get("Address");
    	String Patient_City = Patient_Data.get("City");
    	String Residential_State = Patient_Data.get("Residential State");
    	String Current_Location_State = Patient_Data.get("Current Location State");
    	String Patient_ZIP = Patient_Data.get("ZIP Code");
    	String Patient_Height = Patient_Data.get("Height");
    	String Patient_Weight = Patient_Data.get("Weight");
    	String Proceed_To_Checkout_Directly_Value = Product_Data.get("Proceed to Checkout Directly");
    	Boolean Proceed_To_Checkout_Directly = Boolean.parseBoolean(Proceed_To_Checkout_Directly_Value);

	Residential_State = Residential_State.trim().toUpperCase(Locale.ENGLISH);
	Current_Location_State = Current_Location_State.trim().toUpperCase(Locale.ENGLISH);
	Patient_Phone = Patient_Phone.replaceAll("\\D", "");

	int Patient_Phone_Length = Patient_Phone.length();
	
	if(Patient_Phone_Length == 11 && Patient_Phone.startsWith("1")){
		Patient_Phone = Patient_Phone.substring(1);
	}

	System.out.println();
	System.out.println("========== PATIENT INTAKE FORM ==========");
	System.out.println("Product : " + Product_Name);
	Report_Listen.log_print_in_report().info("Starting intake for: " + Product_Name);

	// Page 1 - Patient Information
	System.out.println();
	System.out.println("---------- PAGE 1 : PATIENT INFORMATION ----------");

	WebElement Page_Indicator = p.Teleform_Page_Indicator();
	rp.wait_for_expected_text(Page_Indicator, "1");
	String Actual_Page = Page_Indicator.getText().trim();
	Assert.assertEquals(Actual_Page, "1");

	WebElement First_Name_Field = p.Teleform_First_Name();
	rp.movetoelement(First_Name_Field);
	First_Name_Field.clear();
	First_Name_Field.sendKeys(First_Name);
	String Actual_First_Name = First_Name_Field.getDomProperty("value");
	System.out.println();
	System.out.println("First Name | Expected: " + First_Name + " | Actual: " + Actual_First_Name);
	Assert.assertEquals(Actual_First_Name, First_Name, "First Name mismatch.");

	WebElement Last_Name_Field = p.Teleform_Last_Name();
	rp.movetoelement(Last_Name_Field);
	Last_Name_Field.clear();
	Last_Name_Field.sendKeys(Last_Name);
	String Actual_Last_Name = Last_Name_Field.getDomProperty("value");
	System.out.println();
	System.out.println("Last Name | Expected: " + Last_Name + " | Actual: " + Actual_Last_Name);
	Assert.assertEquals(Actual_Last_Name, Last_Name, "Last Name mismatch.");

	WebElement Email_Field = p.Teleform_Account_Email();
	rp.movetoelement(Email_Field);
	Email_Field.clear();
	Email_Field.sendKeys(Patient_Email);
	String Actual_Email = Email_Field.getDomProperty("value");
	System.out.println();
	System.out.println("Email | Expected: " + Patient_Email + " | Actual: " + Actual_Email);
	Assert.assertEquals(Actual_Email, Patient_Email, "Email mismatch.");

	String Phone_Entry = "+1" + Patient_Phone;
	String Expected_Phone = "1" + Patient_Phone;

	if(Proceed_To_Checkout_Directly == false){
		Phone_Entry = Patient_Phone;
		Expected_Phone = Patient_Phone;
	}

	WebElement Phone_Field = p.Teleform_Phone();
	rp.movetoelement(Phone_Field);
	Phone_Field.click();
	Phone_Field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	Phone_Field.sendKeys(Phone_Entry);
	Phone_Field.sendKeys(Keys.TAB);
	String Actual_Phone = Phone_Field.getDomProperty("value").replaceAll("\\D", "");
	Assert.assertEquals(Actual_Phone, Expected_Phone, "US mobile phone number mismatch.");

	Teleform_Date_Of_Birth_Selector(Date_Of_Birth, d);

	// Height and weight appear only on some intake forms (e.g. the storefront AsterMigraNova assessment).
	Boolean Height_Field_Visibility = rp.check_element_visibility(p.Teleform_Height, 1);

	if(Height_Field_Visibility == true){

		WebElement Height_Field = p.Teleform_Height();
		rp.movetoelement(Height_Field);
		Height_Field.clear();
		Height_Field.sendKeys(Patient_Height);
		String Actual_Height = Height_Field.getDomProperty("value");
		System.out.println();
		System.out.println("Height | Expected: " + Patient_Height + " | Actual: " + Actual_Height);
		Assert.assertEquals(Actual_Height, Patient_Height, "Height mismatch.");

		WebElement Weight_Field = p.Teleform_Weight();
		Boolean Weight_Field_Visibility = rp.check_element_visibility(Weight_Field, 5);
		Assert.assertTrue(Weight_Field_Visibility == true, "Weight field is not visible.");
		rp.movetoelement(Weight_Field);
		Weight_Field.clear();
		Weight_Field.sendKeys(Patient_Weight);
		String Actual_Weight = Weight_Field.getDomProperty("value");
		System.out.println();
		System.out.println("Weight | Expected: " + Patient_Weight + " | Actual: " + Actual_Weight);
		Assert.assertEquals(Actual_Weight, Patient_Weight, "Weight mismatch.");

	}

	WebElement Sex_Dropdown = p.Teleform_Sex_Dropdown();
	String Actual_Biological_Sex = Intake_Dropdown_Option_Selector(Sex_Dropdown, Biological_Sex, d);

	Assert.assertEquals(Actual_Biological_Sex, Biological_Sex, "Sex for your medical record mismatch.");

	WebElement Reason_Dropdown = p.Teleform_Care_Reason_Dropdown();
	String Actual_Intake_Reason = Intake_Dropdown_Option_Selector(Reason_Dropdown, Intake_Reason, d);

	Assert.assertEquals(Actual_Intake_Reason, Intake_Reason, "Care reason mismatch.");

	WebElement Next_Button = p.Teleform_Continue_Button();
	rp.movetoelement(Next_Button);
	Next_Button.click();

	Page_Indicator = p.Teleform_Page_Indicator();
	rp.wait_for_expected_text(Page_Indicator, "2");
	Actual_Page = Page_Indicator.getText().trim();
	Assert.assertEquals(Actual_Page, "2");
	System.out.println();
	System.out.println("Expected : Page 2");
	System.out.println("Actual   : Page " + Actual_Page);
	System.out.println("Result   : PASS");
	Report_Listen.log_print_in_report().pass("Page 1 | Expected: Page 2 | Actual: Page " + Actual_Page + " | Result: PASS");

	// Page 2 - Address and Current Location
	System.out.println();
	System.out.println("---------- PAGE 2 : ADDRESS AND CURRENT LOCATION ----------");

	WebElement Address_Field = p.Teleform_Address();
	rp.movetoelement(Address_Field);
	Address_Field.clear();
	Address_Field.sendKeys(Patient_Address);
	String Actual_Address = Address_Field.getDomProperty("value");
	System.out.println();
	System.out.println("Address | Expected: " + Patient_Address + " | Actual: " + Actual_Address);
	Assert.assertEquals(Actual_Address, Patient_Address, "Address mismatch.");

	WebElement City_Field = p.Teleform_City();
	rp.movetoelement(City_Field);
	City_Field.clear();
	City_Field.sendKeys(Patient_City);
	String Actual_City = City_Field.getDomProperty("value");
	System.out.println();
	System.out.println("City | Expected: " + Patient_City + " | Actual: " + Actual_City);
	Assert.assertEquals(Actual_City, Patient_City, "City mismatch.");
    
	
	WebElement ZIP_Field = p.Teleform_ZIP();
	rp.movetoelement(ZIP_Field);
	ZIP_Field.clear();
	ZIP_Field.sendKeys(Patient_ZIP);
	String Actual_ZIP = ZIP_Field.getDomProperty("value");
	System.out.println();
	System.out.println("ZIP Code | Expected: " + Patient_ZIP + " | Actual: " + Actual_ZIP);
	Assert.assertEquals(Actual_ZIP, Patient_ZIP, "ZIP Code mismatch.");

	WebElement Residential_State_Dropdown = p.Teleform_Residential_State_Dropdown();
	Intake_Dropdown_Option_Selector(Residential_State_Dropdown, Residential_State, d);

	WebElement Current_Location_State_Dropdown = p.Teleform_Current_Location_State_Dropdown();
	Intake_Dropdown_Option_Selector(Current_Location_State_Dropdown, Current_Location_State, d);

	Next_Button = p.Teleform_Continue_Button();
	rp.movetoelement(Next_Button);
	Next_Button.click();

	Page_Indicator = p.Teleform_Page_Indicator();
	rp.wait_for_expected_text(Page_Indicator, "3");
	Actual_Page = Page_Indicator.getText().trim();
	Assert.assertEquals(Actual_Page, "3");
	System.out.println();
	System.out.println("Expected : Page 3");
	System.out.println("Actual   : Page " + Actual_Page);
	System.out.println("Result   : PASS");
	Report_Listen.log_print_in_report().pass("Page 2 | Expected: Page 3 | Actual: Page " + Actual_Page + " | Result: PASS");

	// Page 3 - Medical History
	System.out.println();
	System.out.println("---------- PAGE 3 : MEDICAL HISTORY ----------");

	Teleform_Question_Selector(Product_Data, d);

	Next_Button = p.Teleform_Continue_Button();
	rp.movetoelement(Next_Button);
	Next_Button.click();

	Page_Indicator = p.Teleform_Page_Indicator();
	rp.wait_for_expected_text(Page_Indicator, "4");
	Actual_Page = Page_Indicator.getText().trim();
	Assert.assertEquals(Actual_Page, "4");
	System.out.println();
	System.out.println("Expected : Page 4");
	System.out.println("Actual   : Page " + Actual_Page);
	System.out.println("Result   : PASS");
	Report_Listen.log_print_in_report().pass("Page 3 | Expected: Page 4 | Actual: Page " + Actual_Page + " | Result: PASS");

	// Page 4 - Visible Symptom Questions
	System.out.println();
	System.out.println("---------- PAGE 4 : YOUR SYMPTOMS ----------");

	Teleform_Question_Selector(Product_Data, d);

	
	Next_Button = p.Teleform_Continue_Button();
	rp.movetoelement(Next_Button); 
	Next_Button.click();

	Page_Indicator = p.Teleform_Page_Indicator();
	rp.wait_for_expected_text(Page_Indicator, "5");
	Actual_Page = Page_Indicator.getText().trim();
	Assert.assertEquals(Actual_Page, "5");
	System.out.println();
	System.out.println("Expected : Page 5");
	System.out.println("Actual   : Page " + Actual_Page);
	System.out.println("Result   : PASS");
	Report_Listen.log_print_in_report().pass("Page 4 | Expected: Page 5 | Actual: Page " + Actual_Page + " | Result: PASS");

	// Page 5 - Review and Consent
	System.out.println();
	System.out.println("---------- PAGE 5 : REVIEW AND CONSENT ----------");

	List<WebElement> Consent_Checkboxes = p.Teleform_Consent_Checkboxes();
	int Consent_Checkboxes_Count = Consent_Checkboxes.size();
	Assert.assertEquals(Consent_Checkboxes_Count, 2, "Expected the adult/accuracy and telehealth consent checkboxes.");

	for(int n=0;n<Consent_Checkboxes_Count;n++){
		WebElement Consent_Checkbox = Consent_Checkboxes.get(n);
		WebElement Consent_Input = Consent_Checkbox.findElement(By.xpath(".//input[@type='radio' or @type='checkbox']"));

		Boolean Consent_Selected = Consent_Input.isSelected();
		if(!Consent_Selected){
			rp.movetoelement(Consent_Checkbox);
			Consent_Checkbox.click();
		}
		else{
			System.out.println();
			System.out.println("Action : Consent " + (n + 1) + " is already selected.");
		}

		Consent_Selected = Consent_Input.isSelected();

		System.out.println();
		System.out.println("Consent " + (n + 1) + " | Expected: true | Actual: " + Consent_Selected);
		Assert.assertTrue(Consent_Selected, "Consent " + (n + 1) + " was not selected.");
		System.out.println();
		System.out.println("Result : PASS");

		Report_Listen.log_print_in_report().pass("Consent " + (n + 1) + " | Expected: true | Actual: " + Consent_Selected + " | Result: PASS");
	}
    rp.Scroll_Down();	// Page 5 - Verify your identity (combined intake and ID verification form)
	Boolean Identity_Section_Visibility = rp.check_element_visibility(p.Teleform_Identity_Heading, 3); 

	if(Identity_Section_Visibility == true){

		Veirfy_Id_form_filling(Patient_Data, Product_Data, true);

	}

	// Intake Form Submission
	System.out.println();
	System.out.println("---------- INTAKE FORM SUBMISSION ----------");

	WebElement Intake_Form = p.Teleform_Main();
	WebElement Submit_Button = p.Teleform_Submit_Button();
	rp.movetoelement(Submit_Button);
	// The storefront page scrolls smoothly after Continue, so a mouse click can land before the button stops moving and do nothing.
	rp.Javascript_Click(Submit_Button);

	if(Proceed_To_Checkout_Directly == true){

		WebElement Submission_Toast = p.Teleform_Submission_Success_Toast;
		Boolean Submission_Success = Teleform_Toast_Detector_Printer(Submission_Toast);

		Assert.assertTrue(Submission_Success, "Page 5 intake submission failed: expected Action Successful | Submitted successfully.");

	}

	if(Proceed_To_Checkout_Directly == false){

		rp.wait_for_invisibilty_of_theElement(Intake_Form);
		System.out.println();
		System.out.println("Storefront Intake | Product: " + Product_Name + " | Result: SUBMITTED");
		Report_Listen.log_print_in_report().pass("Storefront Intake submitted | Product: " + Product_Name + " | Result: PASS");

	}
   
	
}
   
   
   
   public void Teleform_Question_Selector(TreeMap<String,String> Product_Data, WebDriver d){

	Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
	Repeat rp = new Repeat(d);
	System.out.println();
	System.out.println("---------- INTAKE QUESTIONS ----------");

	List<WebElement> Question_Cards = p.Teleform_Choice_Cards();

	for(WebElement Question_Card : Question_Cards){

		Boolean Question_Visible = Question_Card.isDisplayed();

		if(Question_Visible){

			WebElement Question_Label = Question_Card.findElement(By.xpath(".//div[contains(@class,'fieldLabel')]/span[1] | ./p[not(@data-intake-error)] | ./label"));

			String Question = Question_Label.getText().replace("*", "").trim();

			String Data_Key = "Intake Q&A - " + Question;

			String Expected_Answer = Product_Data.get(Data_Key);

			List<WebElement> Answer_Options = Question_Card.findElements(By.xpath(".//label[contains(@class,'ant-radio-wrapper') or contains(@class,'ant-checkbox-wrapper') or ./input[@type='radio' or @type='checkbox']]"));

			Assert.assertFalse(Answer_Options.isEmpty(), "No answer options for: " + Question);

			Answer_Loop:{

				for(WebElement Answer_Option : Answer_Options){

					String Option_Text = Answer_Option.getText().trim();

					Boolean Answer_Option_Displayed = Answer_Option.isDisplayed();
					if(Answer_Option_Displayed == true){

						if(Option_Text.equalsIgnoreCase(Expected_Answer)){

							WebElement Answer_Input = Answer_Option.findElement(By.xpath(".//input[@type='radio' or @type='checkbox']"));
							Boolean Answer_Visible = rp.check_element_visibility(Answer_Option, 5);
							Boolean Answer_Enabled = Answer_Input.isEnabled();

							if(Answer_Visible && Answer_Enabled){

								Boolean Answer_Selected = Answer_Input.isSelected();

								if(!Answer_Selected){

									rp.movetoelement(Answer_Option);
									Answer_Option.click();

								}

								String Actual_Answer = Answer_Option.getText().trim();
								Answer_Selected = Answer_Input.isSelected();
								Assert.assertEquals(Actual_Answer, Expected_Answer, "Intake answer text mismatch: " + Question);
								Assert.assertTrue(Answer_Selected, "Intake answer was not selected: " + Question);
								System.out.println();
								System.out.println("Question        : " + Question);
								System.out.println("Selected Answer : " + Actual_Answer);
								System.out.println("Expected Answer : " + Expected_Answer);
								System.out.println("Selected        : " + Answer_Selected);
								System.out.println("Result          : PASS");
								Report_Listen.log_print_in_report().pass(Question + " | Expected: " + Expected_Answer + " | Actual: " + Actual_Answer + " | Selected: " + Answer_Selected + " | Result: PASS");
								break Answer_Loop;

							}

						}

					}

				}

				Assert.fail("No visible enabled answer option for: " + Question + " | Expected: " + Expected_Answer);

			}

		}

	}

	List<WebElement> Textarea_Cards = p.Teleform_Textarea_Cards();

	for(WebElement Question_Card : Textarea_Cards){

		Boolean Question_Visible = Question_Card.isDisplayed();

		if(Question_Visible){

			WebElement Question_Label = Question_Card.findElement(By.xpath(".//div[contains(@class,'fieldLabel')]/span[1] | ./p[not(@data-intake-error)] | ./label"));
			String Question = Question_Label.getText().replace("*", "").trim();
			String Data_Key = "Intake Q&A - " + Question;

			if(Question.equals("Tell the clinician anything else about your symptoms, triggers, previous tests, or questions.")){

				Data_Key = "Notes";

			}

			String Expected_Answer = Product_Data.get(Data_Key);
			WebElement Answer_Field = Question_Card.findElement(By.xpath(".//textarea"));
			Boolean Answer_Visible = rp.check_element_visibility(Answer_Field, 5);
			Boolean Answer_Enabled = Answer_Field.isEnabled();

			if(Answer_Visible && Answer_Enabled){

				rp.movetoelement(Answer_Field);
				Answer_Field.clear();
				Answer_Field.sendKeys(Expected_Answer);
				Answer_Field.sendKeys(Keys.TAB);
				String Actual_Answer = Answer_Field.getDomProperty("value");
				Assert.assertEquals(Actual_Answer, Expected_Answer, "Intake textarea mismatch: " + Question);
				System.out.println();
				System.out.println("Question        : " + Question);
				System.out.println("Entered Answer  : " + Actual_Answer);
				System.out.println("Expected Answer : " + Expected_Answer);
				System.out.println("Result          : PASS");
				Report_Listen.log_print_in_report().pass(Question + " | Expected: " + Expected_Answer + " | Actual: " + Actual_Answer + " | Result: PASS");

			}

			else{

				Assert.fail("Intake textarea is unavailable: " + Question);

			}

		}

	}

}



   public void Teleform_Date_Of_Birth_Selector(String Date_Of_Birth, WebDriver d){

	Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
	Repeat rp = new Repeat(d);
	DateTimeFormatter Date_Format = DateTimeFormatter.ofPattern("MM/dd/uuuu");
	LocalDate DOB = LocalDate.parse(Date_Of_Birth, Date_Format);
	int DOB_Year = DOB.getYear();
	String Year = String.valueOf(DOB_Year);
	Month DOB_Month = DOB.getMonth();
	String Month = DOB_Month.getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
	String Date = DOB.toString();
	DateTimeFormatter Expected_DOB_Format = DateTimeFormatter.ofPattern("uuuu/MM/dd");
	String Expected_DOB = DOB.format(Expected_DOB_Format);
	System.out.println();
	System.out.println("---------- DATE OF BIRTH ----------");

	WebElement Date_Field = p.Teleform_DOB_Input();
	rp.movetoelement(Date_Field);
	Date_Field.click();
	String Date_Field_Placeholder = Date_Field.getDomAttribute("placeholder");

	if(Date_Field_Placeholder.equals("Select your date of birth")){

		Date_Field.sendKeys(Date_Of_Birth);
		List<WebElement> Day_Options = p.Teleform_DOB_Days();
		WebElement Day_Option = Day_Options.get(0);
		rp.movetoelement(Day_Option);
		Day_Option.click();

		Date_Field = p.Teleform_DOB_Input();
		String Actual_DOB = Date_Field.getDomProperty("value").trim();
		DateTimeFormatter Display_DOB_Format = DateTimeFormatter.ofPattern("MM / dd / uuuu");
		Expected_DOB = DOB.format(Display_DOB_Format);
		Assert.assertEquals(Actual_DOB, Expected_DOB, "Date of Birth mismatch.");
		System.out.println();
		System.out.println("Expected : " + Expected_DOB + " | Actual: " + Actual_DOB + " | Result: PASS");
		Report_Listen.log_print_in_report().pass("DOB | Expected: " + Expected_DOB + " | Actual: " + Actual_DOB + " | Result: PASS");
		return;

	}

	WebElement Year_Button = p.Teleform_DOB_Year_Button();
	rp.movetoelement(Year_Button);
	Year_Button.click();

	for(int Attempt=1; Attempt<=16; Attempt++){
		List<WebElement> Year_Options = p.Teleform_DOB_Years();
		String Previous_Years = "";
		for(WebElement Year_Option : Year_Options){
			Boolean Year_Option_Displayed = Year_Option.isDisplayed();
			if(Year_Option_Displayed == true){
				String Year_Option_Text = Year_Option.getText().trim();
				Previous_Years += "|" + Year_Option_Text;
				if(Year_Option_Text.equals(Year)){
					Boolean Year_Visible = rp.check_element_visibility(Year_Option, 5);
					if(Year_Visible){
						rp.movetoelement(Year_Option);
						Year_Option.click();

						List<WebElement> Month_Options = p.Teleform_DOB_Months();
						int Month_Options_Count = Month_Options.size();
						for(int n=0; n<Month_Options_Count; n++){
							WebElement Month_Option = Month_Options.get(n);
							Boolean Month_Option_Displayed = Month_Option.isDisplayed();
							if(Month_Option_Displayed == true){
								String Month_Option_Text = Month_Option.getText().trim();
								if(Month_Option_Text.equalsIgnoreCase(Month)){
									Boolean Month_Visible = rp.check_element_visibility(Month_Option, 5);
									if(Month_Visible){
										rp.movetoelement(Month_Option);
										Month_Option.click();
										break;
									}
								}
							}
							if(n == Month_Options_Count-1){
								Assert.fail("DOB month not available: " + Month);
							}
						}

						List<WebElement> Day_Options = p.Teleform_DOB_Days();
						int Day_Options_Count = Day_Options.size();
						for(int n=0; n<Day_Options_Count; n++){
							WebElement Day_Option = Day_Options.get(n);
							Boolean Day_Option_Displayed = Day_Option.isDisplayed();
							if(Day_Option_Displayed == true){
								String Day_Option_Title = Day_Option.getDomAttribute("title");
								if(Date.equals(Day_Option_Title)){
									Boolean Day_Visible = rp.check_element_visibility(Day_Option, 5);
									if(Day_Visible){
										rp.movetoelement(Day_Option);
										Day_Option.click();
										break;
									}
								}
							}
							if(n == Day_Options_Count-1){
								Assert.fail("DOB date not available: " + Date);
							}
						}

						Date_Field = p.Teleform_DOB_Input();
						String Actual_DOB = Date_Field.getDomProperty("value").trim();
						Assert.assertEquals(Actual_DOB, Expected_DOB, "Date of Birth mismatch.");
						System.out.println();
						System.out.println("Expected : " + Expected_DOB + " | Actual: " + Actual_DOB + " | Result: PASS");
						Report_Listen.log_print_in_report().pass("DOB | Expected: " + Expected_DOB + " | Actual: " + Actual_DOB + " | Result: PASS");
						return;
					}
				}
			}
		}
		if(Attempt < 16){
			WebElement Previous_Decade = p.Teleform_DOB_Previous_Decade();
			rp.movetoelement(Previous_Decade);
			Previous_Decade.click();
			rp.wait_for_collection_text_change(Year_Options, Previous_Years);
		}
	}
	Assert.fail("DOB year not available: " + Year);
}

   
   
   public String Intake_Dropdown_Option_Selector(WebElement Dropdown, String Expected_Option, WebDriver d){

	Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
	Repeat rp = new Repeat(d);
	
	String Expected_Value = Expected_Option.replaceAll("\\s+", "");
	String Dropdown_Tag = Dropdown.getTagName();
	WebElement Dropdown_Value = Dropdown;
	System.out.println();
	System.out.println("---------- INTAKE DROPDOWN ----------");
	Report_Listen.log_print_in_report().info("Selecting intake dropdown option: " + Expected_Option);
	
	if(Dropdown_Tag.equals("select")){
		rp.movetoelement(Dropdown);
		Select Native_Dropdown = new Select(Dropdown);
		Native_Dropdown.selectByVisibleText(Expected_Option);
		Dropdown_Value = Native_Dropdown.getFirstSelectedOption();
	}
	
	String Selected_Value = Dropdown_Value.getText().replaceAll("\\s+", "");
	if(!Selected_Value.equalsIgnoreCase(Expected_Value)){
		rp.movetoelement(Dropdown);
		Dropdown.click();
		for(int Scroll_Attempt=1; Scroll_Attempt<=15; Scroll_Attempt++){
			List<WebElement> Dropdown_Options = p.Intake_Dropdown_Options();
			for(WebElement Dropdown_Option : Dropdown_Options){
				Boolean Dropdown_Option_Displayed = Dropdown_Option.isDisplayed();
				if(Dropdown_Option_Displayed == true){
					String Option_Text = Dropdown_Option.getText().trim();
					String Option_Value = Option_Text.replaceAll("\\s+", "");
					if(Option_Value.equalsIgnoreCase(Expected_Value)){
						Boolean Option_Visible = rp.check_element_visibility(Dropdown_Option, 5);
						Boolean Option_Enabled = Dropdown_Option.isEnabled();
						if(Option_Visible && Option_Enabled){
							rp.movetoelement(Dropdown_Option);
							Dropdown_Option.click();
							rp.wait_for_selected_value(Dropdown, Expected_Option);
							break;
						}
					}
				}
			}
			String Dropdown_Selected_Value = Dropdown.getText().replaceAll("\\s+", "");
			if(Dropdown_Selected_Value.equalsIgnoreCase(Expected_Value)){
				break;
			}
			else if(Scroll_Attempt < 15){
				List<WebElement> Scroll_Holders = p.Intake_Dropdown_Scroll_Holder();
				for(WebElement Scroll_Holder : Scroll_Holders){
					Boolean Scroll_Holder_Displayed = Scroll_Holder.isDisplayed();
					if(Scroll_Holder_Displayed == true){
						Boolean Holder_Visible = rp.check_element_visibility(Scroll_Holder, 5);
						if(Holder_Visible){
							System.out.println();
							System.out.println("Scroll attempt : " + Scroll_Attempt);
							Actions Scroll_Action = new Actions(d);
							WheelInput.ScrollOrigin Scroll_Origin = WheelInput.ScrollOrigin.fromElement(Scroll_Holder);
							Scroll_Action.scrollFromOrigin(Scroll_Origin, 0, 160).perform();
							break;
						}
					}
				}
			}
		}
	}
	String Actual_Option = Dropdown_Value.getText().trim();
	System.out.println();
	System.out.println("Expected : " + Expected_Option + " | Actual: " + Actual_Option);
	String Actual_Value = Actual_Option.replaceAll("\\s+", "");
	if(Actual_Value.equalsIgnoreCase(Expected_Value)){
		System.out.println();
		System.out.println("Result : PASS");
		Report_Listen.log_print_in_report().pass("Intake dropdown | Expected: " + Expected_Option + " | Actual: " + Actual_Option + " | Result: PASS");
	}
	else{
		System.out.println();
		System.out.println("Result : FAIL | Reason: Requested option was not selected.");
		Report_Listen.log_print_in_report().fail("Intake dropdown | Expected: " + Expected_Option + " | Actual: " + Actual_Option + " | Result: FAIL");
		throw new IllegalStateException("Unable to select intake dropdown option: " + Expected_Option + " | Actual: " + Actual_Option);
	}
	return Actual_Option;
}

   
   
   public Boolean Teleform_Toast_Detector_Printer(WebElement Toast){

	Repeat rp = new Repeat(d);
	String Expected_Toast = "Action Successful | Submitted successfully.";
	Boolean Toast_Visible = rp.check_element_visibility(Toast, 10);

	System.out.println();
	System.out.println("---------- POST SUBMISSION TOAST ----------");
	System.out.println("Expected : " + Expected_Toast);

	if(Toast_Visible){
		String Toast_Message = Toast.getText().trim().replaceAll("\\s*\\r?\\n\\s*", " | ");
		System.out.println();
		System.out.println("Actual : " + Toast_Message);

		if(Expected_Toast.equals(Toast_Message)){
			System.out.println("Result : PASS");
			Report_Listen.log_print_in_report().pass("Intake submission | Expected: " + Expected_Toast + " | Actual: " + Toast_Message + " | Result: PASS");
			return true;
		}
		else{
			System.out.println("Result : FAIL");
			System.out.println("Reason : Submission notification did not match the expected message.");
			Report_Listen.log_print_in_report().fail("Intake submission | Expected: " + Expected_Toast + " | Actual: " + Toast_Message + " | Result: FAIL");
			return false;
		}
	}
	else{
		System.out.println();
		System.out.println("Actual : Notification not displayed.");
		System.out.println("Result : FAIL");
		System.out.println("Reason : Expected success notification was not visible within 10 seconds.");
		Report_Listen.log_print_in_report().fail("Intake submission | Expected: " + Expected_Toast + " | Actual: Notification not displayed | Result: FAIL");
		return false;
	}
}
 

   public void Veirfy_Id_form_filling(TreeMap<String,String> Patient_Data, TreeMap<String,String> Product_Data, Boolean Combined_Intake_Form) throws Exception{

	Patient_Portal_Locaters p = new Patient_Portal_Locaters(d);
	Repeat rp = new Repeat(d);
	Assertion Assert_Check = new Assertion();
	String User_Directory = System.getProperty("user.dir");
	File ID_Verification_Folder = new File(User_Directory, "Images/AsterMD_ID_Verification_QA_Fixtures_20_Images/Images/ID_Verification");

	String Product_Name = Product_Data.get("Product Name");
	String Treatment_Variant = Product_Data.get("Treatment Variant");
	String Patient_Name = Patient_Data.get("First Name") + " " + Patient_Data.get("Last Name");
	String Button_XPath = ".//div[contains(@class,'desktopIncomplete')]//button";
	String ID_Verification_Type = Patient_Data.get("ID Verification Type");



	System.out.println();
	System.out.println("---------- PATIENT ID VERIFICATION ----------");
	System.out.println("Patient : " + Patient_Name);
	System.out.println("Product : " + Product_Name + " | Variant: " + Treatment_Variant);
	System.out.println("ID Type : " + ID_Verification_Type);
	Report_Listen.log_print_in_report().info("Starting ID Verification | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | ID Verification Type: " + ID_Verification_Type);

	// Combined intake and ID verification form: the ID fields are on the last intake page, and the intake Submit sends them.
	if(Combined_Intake_Form == true){

		// SSN
		if(!ID_Verification_Type.equals("Image Only")){

			String SSN = Patient_Data.get("SSN");
			WebElement SSN_Field = p.Teleform_SSN();
			Boolean SSN_Field_Visibility = rp.check_element_visibility(SSN_Field, 5);
			Assert_Check.assertTrue(SSN_Field_Visibility == true, "Intake form SSN field is not visible.");
			rp.Scroll_to_element(SSN_Field);
			rp.movetoelement(SSN_Field);
			SSN_Field.clear();
			SSN_Field.sendKeys(SSN);

			String Actual_SSN = SSN_Field.getDomProperty("value");
			Assert_Check.assertEquals(Actual_SSN, SSN, "Intake form SSN field does not match the DataProvider value.");

			System.out.println();
			System.out.println("---------------- SSN ENTRY ----------------");
			System.out.println("Action : SSN entered on the intake form and field value verified.");
			System.out.println("Result : PASS");
			Report_Listen.log_print_in_report().pass("Intake form SSN entry | Patient: " + Patient_Name + " | Field value matches the DataProvider | Result: PASS");

		}

		if(ID_Verification_Type.equals("Image Only")){

			System.out.println();
			System.out.println("---------------- SSN ENTRY ----------------");
			System.out.println("Action : SSN not entered | ID Verification Type: " + ID_Verification_Type);
			Report_Listen.log_print_in_report().info("Intake form SSN not entered | Patient: " + Patient_Name + " | ID Verification Type: " + ID_Verification_Type);

		}

		// ID Verification Image
		if(!ID_Verification_Type.equals("SSN Only")){

			String ID_Verification_Image = Patient_Data.get("ID Verification Image");
			File ID_Verification_File = new File(ID_Verification_Folder, ID_Verification_Image);
			String ID_Verification_Image_Path = ID_Verification_File.getAbsolutePath();

			WebElement Upload_Section = p.Teleform_Identity_Upload_Section();
			Boolean Upload_Section_Visibility = rp.check_element_visibility(Upload_Section, 5);
			Assert_Check.assertTrue(Upload_Section_Visibility == true, "Intake form ID Verification upload is not visible.");
			rp.Scroll_to_element(Upload_Section);

			WebElement File_Input = p.Teleform_Identity_File_Input();
			File_Input.sendKeys(ID_Verification_Image_Path);

			WebElement Pending_Message = p.Teleform_Identity_Upload_Pending_Message();
			rp.wait_for_invisibilty_of_theElement(Pending_Message);

			System.out.println();
			System.out.println("---------------- ID DOCUMENT SELECTION ----------------");
			String ID_Verification_File_Name = ID_Verification_File.getName();
			System.out.println("Image  : " + ID_Verification_File_Name);
			System.out.println("Action : Image supplied to the intake form ID Verification file input.");
			Report_Listen.log_print_in_report().info("Intake form ID image selected | Patient: " + Patient_Name + " | Image: " + ID_Verification_File_Name);

		}

		if(ID_Verification_Type.equals("SSN Only")){

			System.out.println();
			System.out.println("---------------- ID DOCUMENT SELECTION ----------------");
			System.out.println("Action : Image not uploaded | ID Verification Type: " + ID_Verification_Type);
			Report_Listen.log_print_in_report().info("Intake form ID image not uploaded | Patient: " + Patient_Name + " | ID Verification Type: " + ID_Verification_Type);

		}

		System.out.println();
		System.out.println("Action : ID details filled on the intake form. The intake Submit sends them.");
		Report_Listen.log_print_in_report().info("ID details filled on the intake form | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Sent with the intake Submit.");

	}

	// Separate ID Verification form, opened with the Verify Identity button on the treatment card.
	if(Combined_Intake_Form == false){

		WebElement Active_Section = p.Active_Tab;
		Boolean Active_Section_Visible = rp.check_element_visibility(Active_Section, 5);

		if(Active_Section_Visible){

			rp.movetoelement(Active_Section);
			p.Treatment_Summary_Loader();

			List<WebElement> Treatment_Cards = p.Incomplete_Treatment_Cards;
			Boolean Treatment_Cards_Visible = rp.check_element_visibility(Treatment_Cards, 5);

			if(Treatment_Cards_Visible){

				rp.wait_for_text_in_elements(Treatment_Cards, "Progress:");

				Master_Loop:{

					for(WebElement Treatment_Card : Treatment_Cards){

						String Treatment_Details = Treatment_Card.getText().trim();

						if(Treatment_Details.contains(Product_Name) && Treatment_Details.contains(Treatment_Variant)){

							List<WebElement> Treatment_Buttons = Treatment_Card.findElements(By.xpath(Button_XPath));

							for(WebElement Treatment_Button : Treatment_Buttons){

								Boolean Button_Visible = rp.check_element_visibility(Treatment_Button, 5);

								if(Button_Visible){

									String Treatment_Button_Text = Treatment_Button.getText().trim();
									if(Treatment_Button_Text.contains("Verify Identity")){

										rp.wait_for_theElement_to_be_clickable(Treatment_Button);
										rp.movetoelement(Treatment_Button);
										Treatment_Button.click();

										p.ID_Verification_Form();
										System.out.println();
										System.out.println("Action : ID Verification form opened.");
										Report_Listen.log_print_in_report().info("ID Verification form opened | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant);
                               
										// SSN
										if(!ID_Verification_Type.equals("Image Only")){

											String SSN = Patient_Data.get("SSN");
											WebElement SSN_Field = p.ID_Verification_SSN();
											rp.Scroll_to_element(SSN_Field);
											rp.movetoelement(SSN_Field);
											SSN_Field.clear();
											SSN_Field.sendKeys(SSN);

											String Actual_SSN = SSN_Field.getDomProperty("value");
											Assert_Check.assertEquals(Actual_SSN, SSN, "ID Verification SSN field does not match the DataProvider value.");

											System.out.println();
											System.out.println("---------------- SSN ENTRY ----------------");
											System.out.println("Action : SSN entered and field value verified.");
											System.out.println("Result : PASS");
											Report_Listen.log_print_in_report().pass("ID Verification SSN entry | Patient: " + Patient_Name + " | Field value matches the DataProvider | Result: PASS");

										}

										if(ID_Verification_Type.equals("Image Only")){

											System.out.println();
											System.out.println("---------------- SSN ENTRY ----------------");
											System.out.println("Action : SSN not entered | ID Verification Type: " + ID_Verification_Type);
											Report_Listen.log_print_in_report().info("ID Verification SSN not entered | Patient: " + Patient_Name + " | ID Verification Type: " + ID_Verification_Type);

										}

										// ID Verification Image
										if(!ID_Verification_Type.equals("SSN Only")){

											String ID_Verification_Image = Patient_Data.get("ID Verification Image");
											File ID_Verification_File = new File(ID_Verification_Folder, ID_Verification_Image);
											String ID_Verification_Image_Path = ID_Verification_File.getAbsolutePath();

											WebElement Upload_Section = p.ID_Verification_Upload_Section();
											rp.Scroll_to_element(Upload_Section);

											WebElement File_Input = p.ID_Verification_File_Input();
											File_Input.sendKeys(ID_Verification_Image_Path);

											WebElement Pending_Message = p.Teleform_ID_Upload_Pending_Message();
											rp.wait_for_invisibilty_of_theElement(Pending_Message);

											System.out.println();
											System.out.println("---------------- ID DOCUMENT SELECTION ----------------");
											String ID_Verification_File_Name = ID_Verification_File.getName();
											System.out.println("Image  : " + ID_Verification_File_Name);
											System.out.println("Action : Image supplied to the ID Verification file input.");
											Report_Listen.log_print_in_report().info("ID Verification image selected | Patient: " + Patient_Name + " | Image: " + ID_Verification_File_Name);

											Thread.sleep(1000);

										}

										if(ID_Verification_Type.equals("SSN Only")){

											System.out.println();
											System.out.println("---------------- ID DOCUMENT SELECTION ----------------");
											System.out.println("Action : Image not uploaded | ID Verification Type: " + ID_Verification_Type);
											Report_Listen.log_print_in_report().info("ID Verification image not uploaded | Patient: " + Patient_Name + " | ID Verification Type: " + ID_Verification_Type);

										}

										// Submit
										WebElement Submit_Button = p.ID_Verification_Submit_Button();
										rp.Scroll_to_element(Submit_Button);
										rp.movetoelement(Submit_Button); 
										Submit_Button.click();

										System.out.println();
										System.out.println("---------------- ID VERIFICATION SUBMISSION ----------------");
										System.out.println("Action : Submit button clicked.");
										Report_Listen.log_print_in_report().info("ID Verification Submit clicked | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant);

										WebElement Submission_Toast = p.Teleform_Submission_Success_Toast;
										Boolean Submission_Success = Teleform_Toast_Detector_Printer(Submission_Toast);

										if(Submission_Success){

											System.out.println();
											System.out.println("Patient : " + Patient_Name);
											System.out.println("Product : " + Product_Name);
											System.out.println("Expected: Action Successful | Submitted successfully.");
											System.out.println("Result  : PASS");
											Report_Listen.log_print_in_report().pass("ID Verification form submitted successfully | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | Success notification verified | Result: PASS");

											break Master_Loop;

										}
										else{

											System.out.println();
											System.out.println("Result : FAIL");
											System.out.println("Reason : ID Verification submission success notification was not verified.");
											Report_Listen.log_print_in_report().fail("ID Verification submission | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Reason: Expected submission success notification was not verified.");

											Assert_Check.fail("ID Verification submission failed: expected Action Successful | Submitted successfully.");

										}  

									}

								} 

							}

						}

					}

					String Skip_Message = "ID Verification | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | Result: SKIPPED | Reason: No visible Verify Identity button for the matching product and variant.";

					System.out.println();
					System.out.println(Skip_Message);
					Report_Listen.log_print_in_report().info(Skip_Message);

				}

			}

			if(!Treatment_Cards_Visible){

				String Skip_Message = "ID Verification | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | Result: SKIPPED | Reason: No visible Incomplete Treatments cards.";

				System.out.println();
				System.out.println(Skip_Message);
				Report_Listen.log_print_in_report().info(Skip_Message);

			}

		}

		if(!Active_Section_Visible){

			String Skip_Message = "ID Verification | Patient: " + Patient_Name + " | Product: " + Product_Name + " | Variant: " + Treatment_Variant + " | Result: SKIPPED | Reason: Patient has already been verified. The Active Section is not visible.";

			System.out.println();
			System.out.println(Skip_Message);
			Report_Listen.log_print_in_report().info(Skip_Message);

		}

	}

}




















}
