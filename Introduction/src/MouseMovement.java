import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseMovement {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	driver.manage().window().maximize();
    	
    	driver.get("https://www.spicejet.com");

    	Actions ac = new Actions(driver);
    	
    	ac.moveToElement(driver.findElement(By.xpath("//div[contains(text(), 'Add-ons')]"))).build().perform();
    	
    	
    	driver.findElement(By.xpath("//div[@class='css-76zvg2 r-homxoj r-ubezar' and contains(text(), 'Taxi')]")).click();
	}

}
