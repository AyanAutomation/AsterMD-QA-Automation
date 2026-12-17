package Doctor_network;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.json.Json;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import AsterMD.Project.AsterMD.Data_Reader;
import Listerners.Report_Listen;
import Locaters.Dr_Network_locaters;
import Repeatative_codes.Repeat;
import Store.Frontend_Store_Front;

public class Doctor_network extends Frontend_Store_Front{
	


	public void Simulator_Accessor(WebDriver d) throws IOException, InterruptedException{
		
		
		Dr_Network_locaters p = new Dr_Network_locaters(d);
		Data_Reader f = new Data_Reader();
		Repeat rp = new Repeat(d);

		String url = f.Data_Fetcher("Simulator_URL");
		String Login_id=f.Data_Fetcher("Login_id");
		String Password=f.Data_Fetcher("G_pass");

		System.out.println();
		System.out.println("---------------- DOCTOR NETWORK SIMULATOR ACCESS ----------------");
		Report_Listen.log_print_in_report().info("──────────────────── DOCTOR NETWORK SIMULATOR ACCESS ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Open the Doctor Network Simulator and sign in with the configured Google account.");

		System.out.println();
		System.out.println("Step 1 : Opening Doctor Network Simulator URL: " + url);
		Report_Listen.log_print_in_report().info("<b>Step 1:</b> Open the Doctor Network Simulator URL: " + url);

		WebElement Simulator_Logout_Button = p.simulator_logout_button();
		Boolean check_for_already_present_in_simulator = rp.check_element_visibility(Simulator_Logout_Button, 1);
		
		if(check_for_already_present_in_simulator==false) {
			
		d.navigate().to(url);
		Thread.sleep(800);
		Boolean Simulator_Session_Active = rp.check_element_visibility(Simulator_Logout_Button, 2);

		if(Simulator_Session_Active == true){

			System.out.println();
			System.out.println("Result : Simulator session is already signed in. Google sign-in skipped.");
			Report_Listen.log_print_in_report().info("Simulator session is already signed in | Google sign-in skipped.");

		}
		else{

        WebElement Sign_in_Google_Button = p.Signin_with_Google_Button();

        System.out.println();
        System.out.println("Result : Simulator sign-in page opened. 'Sign in with Google' button is visible.");
        Report_Listen.log_print_in_report().pass("Simulator sign-in page opened. 'Sign in with Google' button is visible.");

        System.out.println();
        System.out.println("Step 2 : Signing in with the configured Google account.");
        Report_Listen.log_print_in_report().info("<b>Step 2:</b> Sign in with the configured Google account.");
        Google_Login(url, Sign_in_Google_Button, Login_id, Password, d);
        
        
        
		System.out.println();
		System.out.println("Step 3 : Verifying the Doctor Network Simulator dashboard after Google sign-in.");
		Report_Listen.log_print_in_report().info("<b>Step 3:</b> Verify the Doctor Network Simulator dashboard after Google sign-in.");
		p.Landed_in_Simulator();
		
		

		System.out.println();
		System.out.println("Landed in Simulator");
		System.out.println("Result : PASS");
		Report_Listen.log_print_in_report().pass("Signed in with Google and landed on the Doctor Network Simulator dashboard.");}

		}

		}
	
	
	
	
	public void Dr_network_Accessor(String Network ,String Module, WebDriver d) throws IOException, InterruptedException{
		
		Dr_Network_locaters p = new Dr_Network_locaters(d);
		Repeat rp = new Repeat(d);
		
		
		Simulator_Accessor(d);
		WebElement Navbar= p.Header_Nav_Bar();
		
		List<WebElement> Nav_options= Navbar.findElements(By.xpath(".//a[contains(@class,'nav-link')]"));
		rp.wait_for_theElement(Nav_options);
		
		Super_loop:
		for(WebElement Nav_option:Nav_options){
			
			String option_text=Nav_option.getText().trim();
			
			if(option_text.contains(Network)){
				
				rp.movetoelement(Nav_option);
				Nav_option.click();
				
				WebElement Dropdown_list=p.Dropdown();
				List<WebElement> Dropdown_options= Dropdown_list.findElements(By.xpath(".//a"));
				rp.wait_for_theElement(Dropdown_options);
				
				for(WebElement Dropdown_option:Dropdown_options){
					
					String Dropdown_option_text=Dropdown_option.getText().trim();
					
					if(Dropdown_option_text.equalsIgnoreCase(Module)){
						
						rp.movetoelement(Dropdown_option);
						Dropdown_option.click();
						rp.wait_for_invisibilty_of_theElement(Dropdown_list);
						break Super_loop;
					}}}}}
	
	
	
	

	public String beluga_visit_check_and_Authorize(TreeMap<String,String> Patient_Data, String Case_ID, String Doctor_Name, WebDriver d) throws IOException, InterruptedException{

		Dr_Network_locaters p = new Dr_Network_locaters(d);
		Repeat rp = new Repeat(d);

		String Patient_Name = Patient_Data.get("First Name") + " " + Patient_Data.get("Last Name");
		String Patient_Email = Patient_Data.get("Email");
		String Network = "Beluga Health";
		String Event = "Prescription written";
		String Target_Endpoint = "My Beluga ( Ayan )";

		Assert.assertTrue(Case_ID.isBlank() == false, "Admin Case ID is required | Patient: " + Patient_Name);
		String CaseID = Case_ID.trim();

		System.out.println();
		System.out.println("---------------- BELUGA VISIT VERIFICATION ----------------");
		System.out.println("Patient: " + Patient_Name + " | Case ID: " + CaseID);
		Report_Listen.log_print_in_report().info("Searching Beluga Visits | Patient: " + Patient_Name + " | Case ID: " + CaseID);

		Dr_network_Accessor(Network, "Visits", d);
		p.Visit_Table();

		WebElement Search_Input = p.Search();
		rp.movetoelement(Search_Input);
		Search_Input.clear();
		Search_Input.sendKeys(CaseID);
		Thread.sleep(800);

		List<WebElement> Rows = p.Visit_Rows();
		Boolean Visit_Rows_Visible = rp.check_element_visibility(Rows, 3);
		Assert.assertTrue(Visit_Rows_Visible == true, "Beluga visit rows did not become visible | Patient: " + Patient_Name);

		Visit_Loop:{

			for(WebElement Row : Rows){

				WebElement Visit_ID_Link = p.Visit_ID_Cell(Row);
				String Actual_ID = Visit_ID_Link.getText().trim();

				if(Actual_ID.contains("..") || Actual_ID.contains("…")){

					Actual_ID = Visit_ID_Link.getDomAttribute("title");

				}

				WebElement Visit_Patient_Cell = p.Visit_Patient_Cell(Row);
				String Actual_Patient_Name = Visit_Patient_Cell.getText().trim().split("\\R", 2)[0].trim();

				if(Actual_Patient_Name.equalsIgnoreCase(Patient_Name) && CaseID.equals(Actual_ID)){

					rp.movetoelement(Row);
					Row.click();

					WebElement Visit_Master_ID_Field = p.Visit_Master_ID();
					String Actual_Master_ID = Visit_Master_ID_Field.getText().trim();
					Assert.assertEquals(Actual_Master_ID, CaseID, "Beluga visit Case ID mismatch.");
					WebElement Visit_Patient_Email_Field = p.Visit_Patient_Email();
					String Actual_Patient_Email = Visit_Patient_Email_Field.getText().trim();
					Assert.assertEquals(Actual_Patient_Email, Patient_Email, "Beluga visit patient email mismatch.");

					System.out.println("Beluga Visit : PASS | Case ID and email verified.");
					Report_Listen.log_print_in_report().pass("Beluga visit verified | Patient: " + Patient_Name + " | Case ID: " + CaseID);
					break Visit_Loop;

				}

			}

			Assert.fail("No Beluga visit matched the patient and Case ID | Patient: " + Patient_Name + " | Case ID: " + CaseID);

		}

		return Webhook_Event_Trigger(Network, Event, Target_Endpoint, CaseID, Patient_Name, Doctor_Name, d);

	}

	public String beluga_swap_visit_check_and_Authorize(TreeMap<String,String> Patient_Data, String Doctor_Name, String Order_Case_ID, WebDriver d) throws IOException, InterruptedException{

		Dr_Network_locaters p = new Dr_Network_locaters(d);
		Repeat rp = new Repeat(d);

		String Patient_Name = Patient_Data.get("First Name") + " " + Patient_Data.get("Last Name");
		String Network = "Beluga Health";
		String Event = "Consult concluded";
		String Target_Endpoint = "My Beluga ( Ayan )";

		System.out.println();
		System.out.println("---------------- BELUGA SWAP VISIT ----------------");
		System.out.println("Patient: " + Patient_Name + " | Order Master ID: " + Order_Case_ID);
		Report_Listen.log_print_in_report().info("Searching the Beluga swap visit | Patient: " + Patient_Name + " | Order Master ID: " + Order_Case_ID);

		Dr_network_Accessor(Network, "Visits", d);

		Swap_Case_Watch_Loop:
		for(int Watch_Count = 1; Watch_Count <= 30; Watch_Count++){

			WebElement Watch_Visit_Table = p.Visit_Table();
			Boolean Watch_Visit_Table_Visibility = rp.check_element_visibility(Watch_Visit_Table, 10);
			Assert.assertTrue(Watch_Visit_Table_Visibility == true, "Beluga Visits table is not visible.");
			WebElement Watch_Search_Input = p.Search();
			Boolean Watch_Search_Input_Visibility = rp.check_element_visibility(Watch_Search_Input, 10);
			Assert.assertTrue(Watch_Search_Input_Visibility == true, "Beluga Visits search field is not visible.");
			rp.movetoelement(Watch_Search_Input);
			Watch_Search_Input.clear();
			Watch_Search_Input.sendKeys(Patient_Name);
			Thread.sleep(800);

			List<WebElement> Watch_Visit_Rows = p.Visit_Table_Rows(Watch_Visit_Table);
			Boolean Watch_Visit_Rows_Visibility = rp.check_element_visibility(Watch_Visit_Rows, 3);

			if(Watch_Visit_Rows_Visibility == true){

				WebElement Newest_Visit_Row = Watch_Visit_Rows.get(0);
				WebElement Newest_Visit_ID_Link = p.Visit_ID_Cell(Newest_Visit_Row);
				String Newest_Visit_ID = Newest_Visit_ID_Link.getText().trim();

				if(Newest_Visit_ID.contains("..") || Newest_Visit_ID.contains("…")){

					Newest_Visit_ID = Newest_Visit_ID_Link.getDomAttribute("title");

				}

				if(Newest_Visit_ID.equals(Order_Case_ID) == false){

					System.out.println("Result : Swap case found in the Beluga Visits list on check " + Watch_Count + " of 30 | Newest visit: " + Newest_Visit_ID + " | Order Master ID: " + Order_Case_ID);
					Report_Listen.log_print_in_report().pass("Swap case created | Found in Beluga Visits on check " + Watch_Count + " of 30 | Newest visit: " + Newest_Visit_ID + " | Order Master ID: " + Order_Case_ID + " | Patient: " + Patient_Name);
					break Swap_Case_Watch_Loop;

				}

			}

			System.out.println("Action : Swap case not in the Beluga Visits list yet (check " + Watch_Count + " of 30). Checking again in 10 seconds.");
			Thread.sleep(10000);
			d.navigate().refresh();

		}

		p.Visit_Table();

		WebElement Search_Input = p.Search();
		rp.movetoelement(Search_Input);
		Search_Input.clear();
		Search_Input.sendKeys(Patient_Name);
		Thread.sleep(800);

		List<WebElement> Rows = p.Visit_Rows();
		Boolean Visit_Rows_Visible = rp.check_element_visibility(Rows, 3);
		Assert.assertTrue(Visit_Rows_Visible == true, "Beluga visit rows did not become visible | Patient: " + Patient_Name);
		int Rows_Count = Rows.size();
		Assert.assertTrue(Rows_Count >= 2, "Swap case not found: the patient has only " + Rows_Count + " Beluga visit | Patient: " + Patient_Name);

		WebElement Swap_Visit_Row = Rows.get(0);
		Boolean Swap_Visit_Row_Visibility = rp.check_element_visibility(Swap_Visit_Row, 5);
		Assert.assertTrue(Swap_Visit_Row_Visibility == true, "Newest Beluga visit row is not visible | Patient: " + Patient_Name);
		WebElement Swap_Visit_ID_Link = p.Visit_ID_Cell(Swap_Visit_Row);
		Boolean Swap_Visit_ID_Link_Visibility = rp.check_element_visibility(Swap_Visit_ID_Link, 5);
		Assert.assertTrue(Swap_Visit_ID_Link_Visibility == true, "Swap visit ID is not visible | Patient: " + Patient_Name);
		String Swap_Case_ID = Swap_Visit_ID_Link.getText().trim();

		if(Swap_Case_ID.contains("..") || Swap_Case_ID.contains("…")){

			Swap_Case_ID = Swap_Visit_ID_Link.getDomAttribute("title");

		}

		Assert.assertTrue(Swap_Case_ID.equals(Order_Case_ID) == false, "Swap case not found: the newest Beluga visit is still the order's own case " + Order_Case_ID + " | Patient: " + Patient_Name);

		System.out.println("Swap Case ID (newest Beluga visit) : " + Swap_Case_ID);
		Report_Listen.log_print_in_report().info("Beluga swap visit found | Patient: " + Patient_Name + " | Case ID: " + Swap_Case_ID);

		String Payload_Doctor_Name = beluga_visit_check_and_Authorize(Patient_Data, Swap_Case_ID, Doctor_Name, d);
		Webhook_Event_Trigger(Network, Event, Target_Endpoint, Swap_Case_ID, Patient_Name, Doctor_Name, d);

		System.out.println();
		System.out.println("Action : Prescription written and Consult concluded sent for the swap case | docName: " + Payload_Doctor_Name);
		Report_Listen.log_print_in_report().info("Beluga swap visit authorized | Prescription written and Consult concluded sent | Case ID: " + Swap_Case_ID + " | docName: " + Payload_Doctor_Name);

		return Swap_Case_ID;

	}

	public void Beluga_Visit_Edited_Patient_Check(TreeMap<String,String> Patient_Data, TreeMap<String,String> Edit_Patient_Data, WebDriver d) throws IOException, InterruptedException{

		Dr_Network_locaters p = new Dr_Network_locaters(d);
		Repeat rp = new Repeat(d);

		String Patient_Email = Patient_Data.get("Email");
		String Edited_Patient_Name = Edit_Patient_Data.get("First Name") + " " + Edit_Patient_Data.get("Last Name");
		String Edited_Phone_Number = Edit_Patient_Data.get("Phone Number");
		String Network = "Beluga Health";

		System.out.println();
		System.out.println("---------------- BELUGA EDITED PATIENT VERIFICATION ----------------");
		System.out.println("Edited Patient: " + Edited_Patient_Name + " | Phone Number: " + Edited_Phone_Number + " | Email: " + Patient_Email);
		Report_Listen.log_print_in_report().info("Searching Beluga Visits for the edited patient | Patient: " + Edited_Patient_Name + " | Email: " + Patient_Email);

		Dr_network_Accessor(Network, "Visits", d);
		p.Visit_Table();

		WebElement Search_Input = p.Search();
		rp.movetoelement(Search_Input);
		Search_Input.clear();
		Search_Input.sendKeys(Edited_Patient_Name);
		Thread.sleep(800);

		List<WebElement> Rows = p.Visit_Rows();
		Boolean Visit_Rows_Visible = rp.check_element_visibility(Rows, 3);
		Assert.assertTrue(Visit_Rows_Visible == true, "No Beluga visit found for the edited patient name | Patient: " + Edited_Patient_Name);

		Visit_Loop:{

			for(WebElement Row : Rows){

				WebElement Visit_Patient_Cell = p.Visit_Patient_Cell(Row);
				String[] Visit_Patient_Lines = Visit_Patient_Cell.getText().trim().split("\\R");
				String Actual_Patient_Name = Visit_Patient_Lines[0].trim();
				int Visit_Patient_Lines_Count = Visit_Patient_Lines.length;
				String Actual_Phone_Number = Visit_Patient_Lines[Visit_Patient_Lines_Count - 1].trim().replaceAll("\\D", "");

				if(Actual_Patient_Name.equalsIgnoreCase(Edited_Patient_Name)){

					System.out.println("Visit Patient | Expected: " + Edited_Patient_Name + " | Actual: " + Actual_Patient_Name);
					System.out.println("Visit Phone   | Expected: " + Edited_Phone_Number + " | Actual: " + Actual_Phone_Number);
					Assert.assertEquals(Actual_Phone_Number, Edited_Phone_Number, "Beluga visit phone number does not show the edited value | Patient: " + Edited_Patient_Name);

					rp.movetoelement(Row);
					Row.click();

					WebElement Visit_Patient_Email_Field = p.Visit_Patient_Email();
					String Actual_Patient_Email = Visit_Patient_Email_Field.getText().trim();
					System.out.println("Visit Email   | Expected: " + Patient_Email + " | Actual: " + Actual_Patient_Email);
					Assert.assertEquals(Actual_Patient_Email, Patient_Email, "Beluga visit email mismatch for the edited patient | Patient: " + Edited_Patient_Name);

					System.out.println("Beluga Edited Patient : PASS | Edited name, phone number and email verified.");
					Report_Listen.log_print_in_report().pass("Beluga visit shows the edited patient | Patient: " + Actual_Patient_Name + " | Phone Number: " + Actual_Phone_Number + " | Email: " + Actual_Patient_Email);
					break Visit_Loop;

				}

			}

			Assert.fail("No Beluga visit matched the edited patient name | Patient: " + Edited_Patient_Name + " | Email: " + Patient_Email);

		}

	}

	public String Webhook_Event_Trigger(String Network, String Event, String Target_Endpoint, String Case_ID, String Patient_Name, String Doctor_Name, WebDriver d) throws IOException, InterruptedException{

		Dr_Network_locaters p = new Dr_Network_locaters(d);
		Repeat rp = new Repeat(d);
		Json Payload_Json = new Json();
		List<Object> Payload_Items = new ArrayList<Object>();

		Assert.assertTrue(Case_ID.isBlank() == false, "Case ID is required for the webhook | Event: " + Event);
		String CaseID = Case_ID.trim();
		String Webhook_Scenario = "Network: " + Network + " | Event: " + Event + " | Endpoint: " + Target_Endpoint + " | Patient: " + Patient_Name + " | Case ID: " + CaseID;

		System.out.println();
		System.out.println("---------------- WEBHOOK EVENT TRIGGER ----------------");
		System.out.println(Webhook_Scenario);
		Report_Listen.log_print_in_report().info("Generating webhook payload | " + Webhook_Scenario);

		Dr_network_Accessor("Shared tools", "Webhook Sender", d);

		WebElement Network_Dropdown = p.network();
		Select Network_Select = new Select(Network_Dropdown);
		Network_Select.selectByVisibleText(Network);
		WebElement Event_Dropdown = p.Event();
		Select Event_Select = new Select(Event_Dropdown);
		Event_Select.selectByVisibleText(Event);
		WebElement Target_Endpoint_Dropdown = p.Target_Endpoint();
		Select Target_Endpoint_Select = new Select(Target_Endpoint_Dropdown);
		Target_Endpoint_Select.selectByVisibleText(Target_Endpoint);

		WebElement Generate = p.Generate_Button();
		rp.movetoelement(Generate);
		Generate.click();

		WebElement Payload_TextArea = p.Payload_JSON();
		String Payload_Value = rp.wait_for_non_empty_textarea_value(Payload_TextArea, 30);
		Object Payload_Data = Payload_Json.toType(Payload_Value, Json.OBJECT_TYPE);
		String Original_Payload = Payload_Json.toJson(Payload_Data);

		String Trimmed_Doctor_Name = Doctor_Name.trim();
		Boolean Override_Doctor = Doctor_Name.isBlank() == false && Trimmed_Doctor_Name.equalsIgnoreCase("N/A") == false;
		String Payload_Case_ID = "";
		String Payload_Doctor_Name = "";

		Payload_Items.add(Payload_Data);

		for(int i=0; i<Payload_Items.size(); i++){

			Object Payload_Item = Payload_Items.get(i);

			if(Payload_Item instanceof Map<?,?> Payload_Object){

				@SuppressWarnings("unchecked")
				Map<String,Object> Payload_Fields = (Map<String,Object>) Payload_Object;

				if(Payload_Fields.containsKey("masterId")){

					Payload_Fields.put("masterId", CaseID);
					Payload_Case_ID = CaseID;

				}

				if(Override_Doctor == true && Payload_Fields.containsKey("docName")){

					Payload_Fields.put("docName", Trimmed_Doctor_Name);

				}

				Object Payload_Doctor_Value = Payload_Fields.get("docName");
				if(Payload_Doctor_Value instanceof String Doctor_Text && Doctor_Text.isBlank() == false){

					Assert.assertTrue(Payload_Doctor_Name.isBlank() || Payload_Doctor_Name.equals(Doctor_Text), "Webhook payload contains different doctor names.");
					Payload_Doctor_Name = Doctor_Text;

				}

				Collection<Object> Payload_Field_Values = Payload_Fields.values();
				Payload_Items.addAll(Payload_Field_Values);

			}
			else if(Payload_Item instanceof List<?> Payload_Array){

				Payload_Items.addAll(Payload_Array);

			}

		}

		Assert.assertEquals(Payload_Case_ID, CaseID, "Generated webhook payload is missing masterId | " + Webhook_Scenario);

		if(Network.equalsIgnoreCase("Beluga Health") && Event.equalsIgnoreCase("Prescription written") && Override_Doctor == true){

			Assert.assertEquals(Payload_Doctor_Name, Trimmed_Doctor_Name, "Generated Prescription written payload is missing docName.");

		}

		String Updated_Payload = Payload_Json.toJson(Payload_Data);

		if(Updated_Payload.equals(Original_Payload) == false){

			Payload_TextArea.clear();
			Payload_TextArea.sendKeys(Updated_Payload);

		}

		String Payload_TextArea_Value = Payload_TextArea.getDomProperty("value");
		Object Actual_Payload = Payload_Json.toType(Payload_TextArea_Value, Json.OBJECT_TYPE);
		Assert.assertTrue(Payload_Data.equals(Actual_Payload), "The webhook textarea did not retain the verified payload.");

		System.out.println("Webhook Payload | Case ID: " + Payload_Case_ID + " | docName: " + Payload_Doctor_Name);
		Report_Listen.log_print_in_report().info("Verified webhook payload | Case ID: " + Payload_Case_ID + " | docName: " + Payload_Doctor_Name);

		WebElement Send_Button = p.Send_Button();
		rp.movetoelement(Send_Button);
		Send_Button.click();

		Boolean Webhook_Success_Visible = p.Webhook_HTTP_200_Success_Visible();
		Assert.assertTrue(Webhook_Success_Visible, "Webhook did not return a visible HTTP 200 result | " + Webhook_Scenario);

		System.out.println("Webhook : PASS | HTTP 200 | " + Webhook_Scenario);
		Report_Listen.log_print_in_report().pass("Webhook returned HTTP 200 | " + Webhook_Scenario + " | docName: " + Payload_Doctor_Name);

		return Payload_Doctor_Name;

	}

}
