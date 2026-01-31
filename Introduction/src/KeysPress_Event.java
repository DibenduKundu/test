import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeysPress_Event {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		Actions ac = new Actions(driver);
		driver.get("https://www.keyboardtester.com/");
		driver.findElement(By.id("launcher")).click();
		//driver.switchTo().frame("aswift_3");
		//driver.findElement(By.id("dismiss-button")).click();
		
		ac.sendKeys(Keys.TAB).build().perform();
		
		
		

	}

}
