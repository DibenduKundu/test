package Steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TagUse {
	
	
	WebDriver driver = new ChromeDriver();
	
	@Given("browser is open")
	public void browser_is_open() {
		driver.manage().window().maximize();
	    
	}

	@And("user is on the page")
	public void user_is_on_the_page() {
	    driver.get("https://practicetestautomation.com/practice-test-login/");
	}

	@When("user enters a text os searh page")
	public void user_enters_a_text_os_searh_page() {
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
	    
	}

	@And("hits enter")
	public void hits_enter() {
		driver.findElement(By.id("submit")).click();
	}

	@Then("user is navigated to loggedin page")
	public void user_is_navigated_to_loggedin_page() {
	    System.out.println("ok");
	}

}
