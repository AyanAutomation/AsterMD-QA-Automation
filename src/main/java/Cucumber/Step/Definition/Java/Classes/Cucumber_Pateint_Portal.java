package Cucumber.Step.Definition.Java.Classes;

import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;

import Patient_Portal.Pateint_Portal;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Cucumber_Pateint_Portal {

	TreeMap<String,String> Patient_Data;
	TreeMap<String,String> Product_Data;
	TreeMap<String,String> Edit_Patient_Data;

	@Given("Pateint_Portal patient data")
	public void Pateint_Portal_patient_data(DataTable Patient_Table) {

		Map<String,String> Patient_Map = Patient_Table.asMap();
		Patient_Data = new TreeMap<String,String>(Patient_Map);
	}

	@Given("Pateint_Portal product data")
	public void Pateint_Portal_product_data(DataTable Product_Table) {

		Map<String,String> Product_Map = Product_Table.asMap();
		Product_Data = new TreeMap<String,String>(Product_Map);
	}

	@Given("Pateint_Portal edit patient data")
	public void Pateint_Portal_edit_patient_data(DataTable Edit_Patient_Table) {

		Map<String,String> Edit_Patient_Map = Edit_Patient_Table.asMap();
		Edit_Patient_Data = new TreeMap<String,String>(Edit_Patient_Map);
	}

	@When("swap_treatment runs")
	public void swap_treatment_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Pateint_Portal Portal = new Pateint_Portal();
		Portal.d = d;
		Portal.Target_url = url;
		Portal.swap_treatment(Patient_Data, Product_Data);
	}

	@When("Video_Visit_Check runs")
	public void Video_Visit_Check_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Pateint_Portal Portal = new Pateint_Portal();
		Portal.d = d;
		Portal.Target_url = url;
		Portal.Video_Visit_Check(Patient_Data, Product_Data);
	}

	@When("Patient_Profile_details_Edit runs")
	public void Patient_Profile_details_Edit_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Pateint_Portal Portal = new Pateint_Portal();
		Portal.d = d;
		Portal.Target_url = url;
		Portal.Patient_Profile_details_Edit(Patient_Data, Edit_Patient_Data);
	}

	@When("Intake_form_filling runs")
	public void Intake_form_filling_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Pateint_Portal Portal = new Pateint_Portal();
		Portal.d = d;
		Portal.Target_url = url;
		Portal.Intake_form_filling(Patient_Data, Product_Data);
	}
}
