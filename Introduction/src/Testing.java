import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Testing {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	driver.manage().window().maximize();
    	driver.get("https://www.globalsqa.com/demo-site/accordion-and-tabs/");
    	
    	Actions ac= new Actions(driver);
    	ac.moveToElement(driver.findElement(By.xpath("//a[@class='no_border' and contains(., 'Tester’s Hub')]"))).build().perform();
    	ac.moveToElement(driver.findElement(By.xpath("//a[@class='no_border sub_menu_parent' and contains(., 'Demo Testing Site')]"))).build().perform();
    	//ac.moveToElement(driver.findElement(By.xpath("//div[@class='subsub_menu' and contains(., 'DatePicker')]"))).build().perform();
    	driver.findElement(By.linkText("DatePicker")).click();

	}

}
