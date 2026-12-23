package Cucumber.Step.Definition.Java.Classes;

import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;

import Vrio.Vrio_Enviorement_setup;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Cucumber_Vrio_Enviorement_setup {

	TreeMap<String,String> Campaign_Data;
	TreeMap<String,String> Product_Data;
	TreeMap<String,String> Offer_Data;

	@Given("Vrio_Enviorement_setup campaign data")
	public void Vrio_Enviorement_setup_campaign_data(DataTable Campaign_Table) {

		Map<String,String> Campaign_Map = Campaign_Table.asMap();
		Campaign_Data = new TreeMap<String,String>(Campaign_Map);
	}

	@Given("Vrio_Enviorement_setup product data")
	public void Vrio_Enviorement_setup_product_data(DataTable Product_Table) {

		Map<String,String> Product_Map = Product_Table.asMap();
		Product_Data = new TreeMap<String,String>(Product_Map);
	}

	@Given("Vrio_Enviorement_setup offer data")
	public void Vrio_Enviorement_setup_offer_data(DataTable Offer_Table) {

		Map<String,String> Offer_Map = Offer_Table.asMap();
		Offer_Data = new TreeMap<String,String>(Offer_Map);
	}

	@When("Campaign_Add runs")
	public void Campaign_Add_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Vrio_Enviorement_setup Vrio = new Vrio_Enviorement_setup();
		Vrio.d = d;
		Vrio.Target_url = url;
		Vrio.Campaign_Add(Campaign_Data);
	}

	@When("item_Add_Vrio runs")
	public void item_Add_Vrio_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Vrio_Enviorement_setup Vrio = new Vrio_Enviorement_setup();
		Vrio.d = d;
		Vrio.Target_url = url;
		Vrio.item_Add_Vrio(Product_Data);
	}

	@When("Campaign_item_Add runs")
	public void Campaign_item_Add_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Vrio_Enviorement_setup Vrio = new Vrio_Enviorement_setup();
		Vrio.d = d;
		Vrio.Target_url = url;
		Vrio.Campaign_item_Add(Product_Data, Campaign_Data, Offer_Data);
	}

	@When("Offer_Add_Vrio runs")
	public void Offer_Add_Vrio_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Vrio_Enviorement_setup Vrio = new Vrio_Enviorement_setup();
		Vrio.d = d;
		Vrio.Target_url = url;
		Vrio.Offer_Add_Vrio(Product_Data, Offer_Data);
	}
}
