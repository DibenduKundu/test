//package Steps;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import io.cucumber.java.en.*;

//public class GoogleSearchSteps {
//	
//	WebDriver driver = null;
//	
//	@Given("browser is open")
//	public void browser_is_open() {
//	    System.out.println("open");
//	    
//	    String prop = System.getProperty("user.dir");
//	    System.setProperty("webdriver.chrome.driver", prop+"/src/test/resources/driver/chromedriver.exe");
//	    
//	    driver = new ChromeDriver();
//	    
//	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	    driver.manage().window().maximize();
//	}
//
//	@And("user is on google search page")
//	public void user_is_on_google_search_page() {
//		driver.get("https://www.google.com");
//		System.out.println("on sp page");
//	}
//
//	@When("user enters a text os searh page")
//	public void user_enters_a_text_os_searh_page() {
//		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("test");
//		System.out.println("test");
//	}
//
//	@And("hits enter")
//	public void hits_enter() {
//		driver.findElement(By.xpath("//input[@class='gNO89b' and contains(@value, 'Google Search')]")).click();
//		System.out.println("enter");
//	}
//
//	@Then("user is navigated to search results")
//	public void user_is_navigated_to_search_results() {
//		System.out.println(driver.getTitle());
//		System.out.println("result");
//	}
//}
