package Steps;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AmazonOrder {
	
	WebDriver driver = new ChromeDriver();

	@Given("Browser is open")
	public void browser_is_open() {
	   driver.get("https://www.amazon.in/");
	}

	@Then("User is login to the page by giving username and password")
	public void user_is_login_to_the_page_by_giving_username_and_password() {
		System.out.println("ID & pass");
	}

	@And("hit enter")
	public void hit_enter() {
		System.out.println("Press Enter");
	}

	@Then("Search a phone")
	public void Search_a_phone() {
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("samsung");
	}

	@Then("Click on search button")
	public void Click_on_search_buttonr() {
		driver.findElement(By.id("nav-search-submit-button")).click();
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
