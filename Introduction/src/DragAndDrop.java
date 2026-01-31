import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	driver.manage().window().maximize();
    	
    	driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
    	driver.navigate().refresh();
    	
    	Actions ac = new Actions(driver);
    	//Switch to frame
    	driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
    	//drag and drop action
    	ac.dragAndDrop(driver.findElement(By.xpath("//li[@class='ui-widget-content ui-corner-tr ui-draggable ui-draggable-handle' and contains(.,'High Tatras 2')]")), 
    			driver.findElement(By.id("trash")))
    	.build().perform();
    	
    	//using click and hold
    	
    	ac.clickAndHold(driver.findElement(By.xpath("//li[@class='ui-widget-content ui-corner-tr ui-draggable ui-draggable-handle' and contains(.,'High Tatras 3')]")))
    	.moveToElement(driver.findElement(By.id("trash"))).release().build().perform();

	}

}
