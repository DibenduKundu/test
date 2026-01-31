import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Frames {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	driver.manage().window().maximize();
    	
    	driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
    	driver.switchTo().frame("frm1");
    	
    	
    	Select sl= new Select(driver.findElement(By.id("selectnav1")));
    	sl.selectByVisibleText("Tutorials");
    	
    	driver.quit();

	}

}
