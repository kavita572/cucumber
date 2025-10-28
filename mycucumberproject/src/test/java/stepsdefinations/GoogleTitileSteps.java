package stepsdefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleTitileSteps {
	
	@Given("The user luanch google URL")
	public void the_user_luanch_google_url() {
	    System.out.println("Url is callling");
	}

	@When("The user reads page title")
	public void the_user_reads_page_title() {
		System.out.println("Reading the title");
	    
	}

	@Then("The user validate page Title")
	public void the_user_validate_page_title() {
		System.out.println("validate page Title");
	    
	}




}
