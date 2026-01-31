//package Steps;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import pages.LoginPage;
//
//public class NewLoginTest_POM {
//	
//	WebDriver driver = new ChromeDriver();
//	
//	LoginPage lp = new LoginPage(driver);
//	
//	@Given("user is on login page")
//	public void user_is_on_login_page() {
//		
//		//String prop = System.getProperty("user.dir");
//	   // System.setProperty("webdriver.chrome.driver", prop+"/src/test/resources/driver/chromedriver.exe");
//		//driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		
//		driver.get("https://practicetestautomation.com/practice-test-login/");
//	}
//
//	@When("user enters text on {string} and {string} box")
//	public void user_enters_text_on_username_and_password_box(String username, String Password) {
//		
//		//driver.findElement(By.id("username")).sendKeys(username);
//		//driver.findElement(By.id("password")).sendKeys(Password);
//		
//		lp.EnterUserName(username);
//		lp.EnterPassword(Password);
//	    
//	}
//
//	@Then("clicks on login button")
//	public void clicks_on_login_button() {
//		
//		driver.findElement(By.id("submit")).click();
//	    
//	}
//
//	@And("user is navigated to logged in page")
//	public void user_is_navigated_to_logged_in_page() {
//		
//		String s = driver.getCurrentUrl();
//		boolean w= s.equalsIgnoreCase("https://practicetestautomation.com/logged-in-successfully/");
//		
//		System.out.println(w);
//		
//		driver.quit();	    
//	}
//}
