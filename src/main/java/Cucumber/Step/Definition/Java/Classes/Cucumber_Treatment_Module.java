package Cucumber.Step.Definition.Java.Classes;

import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;

import AsterMD.Project.AsterMD.Treatment_Module;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Cucumber_Treatment_Module {

	TreeMap<String,String> Patient_Data;
	TreeMap<String,String> Product_Data;

	@Given("Treatment_Module patient data")
	public void Treatment_Module_patient_data(DataTable Patient_Table) {

		Map<String,String> Patient_Map = Patient_Table.asMap();
		Patient_Data = new TreeMap<String,String>(Patient_Map);
	}

	@Given("Treatment_Module product data")
	public void Treatment_Module_product_data(DataTable Product_Table) {

		Map<String,String> Product_Map = Product_Table.asMap();
		Product_Data = new TreeMap<String,String>(Product_Map);
	}

	@When("Treatment_Patient_Details_Check runs")
	public void Treatment_Patient_Details_Check_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Treatment_Module Treatment = new Treatment_Module();
		Treatment.d = d;
		Treatment.Target_url = url;
		Treatment.Treatment_Patient_Details_Check(Patient_Data, Product_Data);
	}

	@When("Swap_Treatment_Approval runs")
	public void Swap_Treatment_Approval_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Treatment_Module Treatment = new Treatment_Module();
		Treatment.d = d;
		Treatment.Target_url = url;
		Treatment.Swap_Treatment_Approval(Patient_Data, Product_Data);
	}

	@When("Intake_form_Admin_Check runs")
	public void Intake_form_Admin_Check_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Treatment_Module Treatment = new Treatment_Module();
		Treatment.d = d;
		Treatment.Target_url = url;
		Treatment.Intake_form_Admin_Check(Patient_Data, Product_Data);
	}
}
