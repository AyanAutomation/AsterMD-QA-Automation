package Cucumber.Step.Definition.Java.Classes;

import org.openqa.selenium.WebDriver;

import AsterMD.Project.AsterMD.Logout;
import io.cucumber.java.en.When;

public class Cucumber_Logout {

	@When("logout runs")
	public void logout_by_cucumber() throws Exception {

		WebDriver d = Base_Cucumber.d;
		String url = Base_Cucumber.Target_url;
		Logout Log_Out = new Logout();
		Log_Out.d = d;
		Log_Out.Target_url = url;
		Log_Out.logout();
	}
}
