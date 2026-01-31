import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HtmlunitDriver {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    	
    	ChromeOptions options = new ChromeOptions();
    	options.addArguments("--headless");
    	//options.addArguments("--window-size=190,1080");
    	WebDriver driver = new ChromeDriver(options);
    	
    	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	//driver.manage().window().maximize();
    	
    	driver.get("https://practicetestautomation.com/practice-test-login/");
    	
    	System.out.println("Before login:"+ driver.getTitle());
    	
    	driver.findElement(By.id("username")).sendKeys("student");
    	driver.findElement(By.id("password")).sendKeys("Password123");
    	driver.findElement(By.id("submit")).click();
    	
    	System.out.println("After login:"+ driver.getTitle());

	}

}
