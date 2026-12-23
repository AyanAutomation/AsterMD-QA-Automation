package Cucumber.Step.Definition.Java.Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;

import Store.Frontend_Store_Front;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Cucumber_Frontend_Store_Front {

	TreeMap<String,String> Patient_Data;
	TreeMap<String,String> Product_Data;
	List<TreeMap<String,String>> Cart_Product_Datas = new ArrayList<TreeMap<String,String>>(); // One map per "cart product data" step, in the feature's order.

	@Given("Frontend_Store_Front patient data")
	public void Frontend_Store_Front_patient_data(DataTable Patient_Table) {

		Map<String,String> Patient_Map = Patient_Table.asMap();
		Patient_Data = new TreeMap<String,String>(Patient_Map);
	}

	@Given("Frontend_Store_Front product data")
	public void Frontend_Store_Front_product_data(DataTable Product_Table) {

		Map<String,String> Product_Map = Product_Table.asMap();
		Product_Data = new TreeMap<String,String>(Product_Map);
	}

	@Given("Frontend_Store_Front cart product data")
	public void Frontend_Store_Front_cart_product_data(DataTable Cart_Product_Table) {

		Map<String,String> Cart_Product_Map = Cart_Product_Table.asMap();
		TreeMap<String,String> Cart_Product_Data = new TreeMap<String,String>(Cart_Product_Map);
		Cart_Product_Datas.add(Cart_Product_Data);
	}

	@When("Product_Choose runs")
	public void Product_Choose_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Frontend_Store_Front Store = new Frontend_Store_Front();
		Store.d = d;
		Store.Target_url = url;
		Store.Product_Choose(Patient_Data, Product_Data);
	}

	@When("Multiple_Product_Choose runs")
	public void Multiple_Product_Choose_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Frontend_Store_Front Store = new Frontend_Store_Front();
		Store.d = d;
		Store.Target_url = url;
		Store.Multiple_Product_Choose(Patient_Data, Cart_Product_Datas);
	}
}
