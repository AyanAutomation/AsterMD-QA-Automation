package Cucumber.Step.Definition.Java.Classes;

import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;

import AsterMD.Project.AsterMD.Channels_Module;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Cucumber_Channels_Module {

	TreeMap<String,String> Channel_Data;
	TreeMap<String,String> Product_Data;
	TreeMap<String,String> FAQ_Data;
	TreeMap<String,String> Patient_Portal_Data;

	@Given("Channels_Module channel data")
	public void Channels_Module_channel_data(DataTable Channel_Table) {

		Map<String,String> Channel_Map = Channel_Table.asMap();
		Channel_Data = new TreeMap<String,String>(Channel_Map);
	}

	@Given("Channels_Module product data")
	public void Channels_Module_product_data(DataTable Product_Table) {

		Map<String,String> Product_Map = Product_Table.asMap();
		Product_Data = new TreeMap<String,String>(Product_Map);
	}

	@Given("Channels_Module faq data")
	public void Channels_Module_faq_data(DataTable FAQ_Table) {

		Map<String,String> FAQ_Map = FAQ_Table.asMap();
		FAQ_Data = new TreeMap<String,String>(FAQ_Map);
	}

	@Given("Channels_Module patient portal data")
	public void Channels_Module_patient_portal_data(DataTable Patient_Portal_Table) {

		Map<String,String> Patient_Portal_Map = Patient_Portal_Table.asMap();
		Patient_Portal_Data = new TreeMap<String,String>(Patient_Portal_Map);
	}

	@When("Channel_Add runs")
	public void Channel_Add_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Channels_Module Channels = new Channels_Module();
		Channels.d = d;
		Channels.Target_url = url;
		Channels.Channel_Add(Channel_Data);
	}

	@When("Beluga_Dr_Network_Channel_Connector runs")
	public void Beluga_Dr_Network_Channel_Connector_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Channels_Module Channels = new Channels_Module();
		Channels.d = d;
		Channels.Target_url = url;
		Channels.Beluga_Dr_Network_Channel_Connector();
	}

	@When("Patient_Channel_login_configuration_setup runs")
	public void Patient_Channel_login_configuration_setup_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Channels_Module Channels = new Channels_Module();
		Channels.d = d;
		Channels.Target_url = url;
		Channels.Patient_Channel_login_configuration_setup();
	}

	@When("Product_Assign_in_Channel_Add runs")
	public void Product_Assign_in_Channel_Add_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Channels_Module Channels = new Channels_Module();
		Channels.d = d;
		Channels.Target_url = url;
		Channels.Product_Assign_in_Channel_Add(Product_Data);
	}

	@When("Patient_Portal_FAQ_Add runs")
	public void Patient_Portal_FAQ_Add_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Channels_Module Channels = new Channels_Module();
		Channels.d = d;
		Channels.Target_url = url;
		Channels.Patient_Portal_FAQ_Add(FAQ_Data);
	}

	@When("Patient_Portal_Create runs")
	public void Patient_Portal_Create_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Channels_Module Channels = new Channels_Module();
		Channels.d = d;
		Channels.Target_url = url;
		Channels.Patient_Portal_Create(Patient_Portal_Data, FAQ_Data);
	}
}
