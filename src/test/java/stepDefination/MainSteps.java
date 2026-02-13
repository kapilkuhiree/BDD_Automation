package stepDefination;

import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MainSteps {
	@Given("User is on NetBanking landing page")
	public void user_is_on_net_banking_landing_page() {
	    // Write code here that turns the phrase above into concrete actions 
	  System.out.println("Landed on home page");
	}
	@When("^User is login into application with (.+) and password (.+)$")
	public void user_is_login_into_application_with_and_password(String username, String password) {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println(username +" "+ password );
	}
	@Then("Home Page is displayed")
	public void home_page_is_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Home page is displayed");;
	}
	@Then("Cards are displayed")
	public void cards_are_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Cards are displayed");
	}
	@Given("User is on pratice landing page")
	public void user_is_on_pratice_landing_page() {
	    System.out.println("landed on pratice page");
	}
	@When("User is signup into application")
	public void user_is_signup_into_application(List<String> data) {
		System.out.println(data.get(0));
		System.out.println(data.get(1));
		System.out.println(data.get(2));
		System.out.println(data.get(3));
	 
	}
	@Given("Steup entries in data base")
	public void steup_entries_in_data_base() {
	   System.out.println("*******************");
	   System.out.println("setup entires");
	}
	@When("launch the browser from config variable")
	public void launch_the_browser_from_config_variable() {
		  System.out.println("*******************");
		   System.out.println("launch");
	}
	@When("Hit the home page url of Banking site")
	public void hit_the_home_page_url_of_banking_site() {
		  System.out.println("*******************");
		   System.out.println("HIt URl");
	}	
}
