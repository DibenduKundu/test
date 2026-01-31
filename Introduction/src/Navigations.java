import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigations {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	driver.manage().window().maximize();
    	
    	driver.get("https://www.google.com");
    	driver.get("https://www.facebook.com");
    	//navigation
    	driver.navigate().back();
    	driver.navigate().forward();
    	driver.navigate().refresh();

	}

}
