package Cucumber.Step.Definition.Java.Classes;

import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;

import AsterMD.Project.AsterMD.Patient_Module;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Cucumber_Patient_Module {

	TreeMap<String,String> Patient_Data;

	@Given("Patient_Module patient data")
	public void Patient_Module_patient_data(DataTable Patient_Table) {

		Map<String,String> Patient_Map = Patient_Table.asMap();
		Patient_Data = new TreeMap<String,String>(Patient_Map);
	}

	@When("Add_Patient runs")
	public void Add_Patient_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Patient_Module Patient = new Patient_Module();
		Patient.d = d;
		Patient.Target_url = url;
		Patient.Add_Patient(Patient_Data);
	}

	@When("Patient_Edit runs")
	public void Patient_Edit_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Patient_Module Patient = new Patient_Module();
		Patient.d = d;
		Patient.Target_url = url;
		Patient.Patient_Edit(Patient_Data);
	}
}
