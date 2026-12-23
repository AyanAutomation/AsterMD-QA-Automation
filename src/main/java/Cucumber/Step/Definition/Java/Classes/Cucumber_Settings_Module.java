package Cucumber.Step.Definition.Java.Classes;

import org.openqa.selenium.WebDriver;

import AsterMD.Project.AsterMD.Settings_Module;
import io.cucumber.java.en.When;

public class Cucumber_Settings_Module {

	@When("Extension_Id_Configure runs")
	public void Extension_Id_Configure_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Settings_Module Settings = new Settings_Module();
		Settings.d = d;
		Settings.Target_url = url;
		Settings.Extension_Id_Configure();
	}
}
