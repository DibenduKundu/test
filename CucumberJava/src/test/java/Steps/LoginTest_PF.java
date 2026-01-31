package Steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pagefactory.LoginPage_PF;

public class LoginTest_PF {
	
	WebDriver driver = new ChromeDriver();
	
	LoginPage_PF lp = new LoginPage_PF(driver);
	
	@Given("user is on login page")
	public void user_is_on_login_page() {
		
		driver.manage().window().maximize();
		
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}

	@When("user enters text on {string} and {string} box")
	public void user_enters_text_on_username_and_password_box(String username, String Password) {
		
		lp.enterUN(username);
		lp.enterPW(Password);
	    
	}

	@Then("clicks on login button")
	public void clicks_on_login_button() {
		
		lp.smt();
	    
	}

	@And("user is navigated to logged in page")
	public void user_is_navigated_to_logged_in_page() {
		
		String s = driver.getCurrentUrl();
		boolean w= s.equalsIgnoreCase("https://practicetestautomation.com/logged-in-successfully/");
		
		System.out.println(w);
		
		driver.quit();	    
	}
}
