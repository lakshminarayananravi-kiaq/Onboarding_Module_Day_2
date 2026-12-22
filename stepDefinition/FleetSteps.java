package stepDefinition;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

import DriverFactory.DriverFactory;
import Pages.FleetPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.FakerUtils;

public class FleetSteps {
	
	private String regNo;
	
	//Get fleet page using the current browser
	private FleetPage fleetPage() {
		return new FleetPage(DriverFactory.getDriver());
	}
	
	public void fleet_page_should_be_displayed() {
		Assert.assertTrue(fleetPage().isFleetPageDisplayed());
	}
	
	@When("click the Add vehicle button")
	public void user_clicks_on_add_vehicle_button() {
		fleetPage().clickAddVehicle();
	}
	
	@And("user fills vehicle details")
	public void user_fills_vehicle_details(DataTable dataTable) {
		Map<String, String> data= new HashMap<>(dataTable.asMap());
		
		if("FAKER_REGNO".equals(data.get("Registration Plate"))) {
			data.put("Registration Plate", FakerUtils.getVehicleRegNo());
		}
		
		regNo=data.get("Registration Plate");
		fleetPage().fillVehicleDetails(data);	
	}
	
	@And("user clicks on Save Vehicle button")
	public void user_clicks_on_save_vehicle_button() {
		fleetPage().clickSaveVehicle();	
	}
	
	
	@Then("new vehicle should be shown in the list")
	public void new_vehicle_should_be_shown_in_the_vehicle_lis() {
		Assert.assertTrue(fleetPage().isVehicleList(regNo),
				"Vehicle not found in list: " + regNo);
	}

}
