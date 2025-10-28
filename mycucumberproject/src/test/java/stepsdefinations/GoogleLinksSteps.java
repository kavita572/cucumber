package stepsdefinations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleLinksSteps {
	WebDriver driver;
	
	@Given("I Open Google URL {string}")
	public void i_open_google_url(String url) {
	    driver=new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   driver.get(url);
	}

	@When("I click on Gmail Link")
	public void i_click_on_gmail_link() {
		driver.findElement(By.linkText("Gmail")).click();
	    
	}

	@Then("Gmail page should opened")
	public void gmail_page_should_opened() {
		driver.getTitle().contains("Gmail");
		
	   
	}

	@When("I close")
	public void i_close() {
		driver.quit();
	   
	}

	@When("I click on Images Link")
	public void i_click_on_images_link() {
	  driver.findElement(By.linkText("Images")).click();
	}

	@Then("Images page should opened")
	public void images_page_should_opened() {
		driver.getTitle().contains("Images");
	}

	/*
	 * @When("I close browser") public void i_close_browser() {
	 * 
	 * }
	 */

	@When("I click on Adv Link")
	public void i_click_on_adv_link() {
		driver.findElement(By.linkText("Advertising")).click();
	    
	}

	@Then("Adv page should opened")
	public void adv_page_should_opened() {
		driver.getTitle().concat("Advertising");
	    
	}

	@When("I click on Business Link")
	public void i_click_on_business_link() {
		driver.findElement(By.linkText("Business")).click();
	}

	@Then("Business page should opened")
	public void business_page_should_opened() {
		driver.getTitle().contains("Business");
	   
	}



	

}
