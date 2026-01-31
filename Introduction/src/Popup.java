import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Popup {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	driver.manage().window().maximize();
    	
    	driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
    	
    	driver.findElement(By.xpath("//button[@id='promptBox']")).click();
    	//driver.findElement(By.xpath("//a[@id='prompt']")).click();
    	
    	Alert al = driver.switchTo().alert();
    	//al.accept();
    	al.sendKeys("test");
    	al.accept();
    	//file upload
    	driver.get("https://practice.expandtesting.com/upload");
    	
    	driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\diben\\Downloads\\pan.png");

	}

}
