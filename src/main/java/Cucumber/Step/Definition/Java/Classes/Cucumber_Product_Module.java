package Cucumber.Step.Definition.Java.Classes;

import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;

import AsterMD.Project.AsterMD.Product_Module;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Cucumber_Product_Module {

	TreeMap<String,String> Lab_Test_Data = new TreeMap<String,String>(); // Stays empty when the scenario has no lab test data step, like combined_data_provider's empty lab map.
	TreeMap<String,String> Category_Data;
	TreeMap<String,String> Product_Data;

	@Given("Product_Module lab test data")
	public void Product_Module_lab_test_data(DataTable Lab_Test_Table) {

		Map<String,String> Lab_Test_Map = Lab_Test_Table.asMap();
		Lab_Test_Data = new TreeMap<String,String>(Lab_Test_Map);
	}

	@Given("Product_Module category data")
	public void Product_Module_category_data(DataTable Category_Table) {

		Map<String,String> Category_Map = Category_Table.asMap();
		Category_Data = new TreeMap<String,String>(Category_Map);
	}

	@Given("Product_Module product data")
	public void Product_Module_product_data(DataTable Product_Table) {

		Map<String,String> Product_Map = Product_Table.asMap();
		Product_Data = new TreeMap<String,String>(Product_Map);
	}

	@When("Lab_Test_ADD runs")
	public void Lab_Test_ADD_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Product_Module Product = new Product_Module();
		Product.d = d;
		Product.Target_url = url;
		Product.Lab_Test_ADD(Lab_Test_Data);
	}

	@When("Category_Add runs")
	public void Category_Add_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Product_Module Product = new Product_Module();
		Product.d = d;
		Product.Target_url = url;
		Product.Category_Add(Category_Data);
	}

	@When("Product_Add runs")
	public void Product_Add_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Product_Module Product = new Product_Module();
		Product.d = d;
		Product.Target_url = url;
		Product.Product_Add(Category_Data, Lab_Test_Data, Product_Data);
	}

	@When("Variant_Adder runs")
	public void Variant_Adder_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Product_Module Product = new Product_Module();
		Product.d = d;
		Product.Target_url = url;
		Product.Variant_Adder(Product_Data);
	}

	@When("Product_Delete runs")
	public void Product_Delete_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Product_Module Product = new Product_Module();
		Product.d = d;
		Product.Target_url = url;
		Product.Product_Delete(Product_Data);
	}
}
