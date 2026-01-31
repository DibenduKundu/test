package Steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class StepDefination {
	
	WebDriver driver = null;
	
	
	@Given("brower is open")
	public void brower_is_open() {
		
		System.getProperty("webdriver.chrome.driver","C:/chromedriver");
		driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
	}

	@When("after that we will fill details of the box")
	public void after_that_we_will_fill_details_of_the_box() {
	    driver.findElement(By.id("name")).sendKeys("Dibendu");
	    driver.findElement(By.id("email")).sendKeys("kundu@gmail.com");
	}

	@And("click on dynamic button")
	public void click_on_dynamic_button() {
	    driver.findElement(By.name("start")).click();
	}

	@Then("close the browser")
	public void close_the_browser() {
		System.out.println("QUIT");
	    if(driver!=null) {
	    	driver.close();
	    }
	}

}
