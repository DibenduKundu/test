package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class AmazonOrder {

	@Given("Browser is open")
	public void browser_is_open() {
	    System.out.println("Open Chrome");
	}

	@Then("User is login to the page by giving username and password")
	public void user_is_login_to_the_page_by_giving_username_and_password() {
		System.out.println("ID & pass");
	}

	@And("hit enter")
	public void hit_enter() {
		System.out.println("Press Enter");
	}

	@Then("user go to Your order section")
	public void user_go_to_your_order_section() {
		System.out.println("Go to order section");
	}

	@Then("Click on recent order")
	public void click_on_recent_order() {
		System.out.println("recent order===============");
	}

	@Then("Click on Buy again order")
	public void click_on_buy_again_order() {
		System.out.println("Buy again order=====================");
	}

	@Then("Click on Not yet shipped order")
	public void click_on_not_yet_shipped_order() {
		System.out.println("Not yet shipped order================");
	}
}
