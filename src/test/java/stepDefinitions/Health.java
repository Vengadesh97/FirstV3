package stepDefinitions;

import org.bs.BaseClass;
import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Health extends BaseClass {

	@Given("the user click the Add button for medication")
	public void the_user_click_the_add_button_for_medication() throws InterruptedException {
		Thread.sleep(10000);
		healthPage.leftSideHealthButton();
		Thread.sleep(10000);
		healthPage.medicationPlusButton();
		Thread.sleep(10000);
		String actual = healthPage.addMedicationText();
		Assert.assertEquals("Add Medication", actual);
	}

	@When("the user Fill the mandatory fields and click on save")
	public void the_user_fill_the_mandatory_fields_and_click_on_save() {
		healthPage.medicalCondition("Allergies");
		healthPage.medicationName("Skin allergies");
		healthPage.strengthValue("200");
		healthPage.unitClickAndSelect("mcg");
		healthPage.startDate();
		healthPage.DateSelect("2025", "SEPT", "15");
		healthPage.frequencyClickAndSelect("AS Needed");
		healthPage.saveButton();

	}

	@Then("Verify that the added details appear in the list")
	public void verify_that_the_added_details_appear_in_the_list() {
		System.out.println("Successfully added");
	}

}
