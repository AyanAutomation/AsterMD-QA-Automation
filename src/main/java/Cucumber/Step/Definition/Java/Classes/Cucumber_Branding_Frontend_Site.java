package Cucumber.Step.Definition.Java.Classes;

import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;

import Branding.FrontendSite.Branding_Frontend_Site;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Cucumber_Branding_Frontend_Site {

	TreeMap<String,String> Footer_Form_Data;

	@Given("Branding_Frontend_Site footer form data")
	public void Branding_Frontend_Site_footer_form_data(DataTable Footer_Form_Table) {

		Map<String,String> Footer_Form_Map = Footer_Form_Table.asMap();
		Footer_Form_Data = new TreeMap<String,String>(Footer_Form_Map);
	}

	@When("Footer_Form_Fillup runs")
	public void Footer_Form_Fillup_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Branding_Frontend_Site Branding = new Branding_Frontend_Site();
		Branding.d = d;
		Branding.Target_url = url;
		Branding.Footer_Form_Fillup(Footer_Form_Data);
	}
}
