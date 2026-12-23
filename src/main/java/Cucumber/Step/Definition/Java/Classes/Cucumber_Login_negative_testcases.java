package Cucumber.Step.Definition.Java.Classes;

import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebDriver;

import Negative_Testcases.Login_negative_testcases;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Cucumber_Login_negative_testcases {

	TreeMap<String,String> Login_Data;

	@Given("Login_negative_testcases login data")
	public void Login_negative_testcases_login_data(DataTable Login_Table) {

		Map<String,String> Login_Map = Login_Table.asMap();
		Login_Data = new TreeMap<String,String>(Login_Map);
	}

	@When("login_validation runs")
	public void login_validation_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Login_negative_testcases Negative_Login = new Login_negative_testcases();
		Negative_Login.d = d;
		Negative_Login.Target_url = url;
		Negative_Login.login_validation(Login_Data);
	}
}
