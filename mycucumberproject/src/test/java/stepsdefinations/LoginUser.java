package stepsdefinations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class LoginUser {

	  WebDriver driver;

		@Given("The user launches the application URL in the browser")
		public void the_user_launches_the_application_url_in_the_browser() {
			
			    driver=new ChromeDriver();
			    driver.manage().window().maximize();
			    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			    driver.get("https://automationexercise.com");
		}

		@When("The user navigates to the home page")
		public void the_user_navigates_to_the_home_page() {
		String currentURL=driver.getCurrentUrl();
		Assert.assertTrue(currentURL.contains("https://automationexercise.com/"));
		
		   
		}

		@Then("The home page should be visible successfully")
		public void the_home_page_should_be_visible_successfully() {
		String title=driver.getTitle();
		String expectedString="Automation Exercise";
		Assert.assertTrue(title.contains(expectedString));
			
		    
		}

		@When("The user clicks on the Signup \\/ Login button")
		public void the_user_clicks_on_the_signup_login_button() {
			driver.findElement(By.partialLinkText("Login")).click();
			
		    
		}

		@Then("Login to your account should be visible")
		public void login_to_your_account_should_be_visible() {
			String expectedUrl = "https://automationexercise.com/login";  // Replace with your actual login page URL
		    String currentUrl = driver.getCurrentUrl();

		    Assert.assertEquals(currentUrl, expectedUrl, "The current URL does not match the expected login page URL.");
		    
		}
}
