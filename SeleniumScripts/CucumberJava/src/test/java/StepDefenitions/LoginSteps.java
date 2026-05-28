package StepDefenitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	

	@Given("user is on login page")
	public void user_is_on_login_page() {
	    // Write code here that turns the phrase above into concrete actions
		
	System.out.println("Inside step user is on login page");
	    //throw new io.cucumber.java.PendingException();
	}

	@When("user enters username and password")
	public void user_enters_username_and_password() {
	    // Write code here that turns the phrase above into concrete actions
		
		System.out.println("Inside step user enters user name and password");
	    //throw new io.cucumber.java.PendingException();
	}

	@And("clicks on login button")
	public void clicks_on_login_button() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Inside step click on login");
	    //throw new io.cucumber.java.PendingException();
	}

	@Then("user is navigated to Home Page")
	public void user_is_navigated_to_home_page() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Inside step Navigate to Home page");
	    //throw new io.cucumber.java.PendingException();
	}

	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		


	}

}
