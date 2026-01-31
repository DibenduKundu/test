import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Object_repository {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		Properties pro = new Properties();
		
		FileInputStream file = new FileInputStream("I:\\NewSelenium\\Introduction\\src\\config.properties");
		
		pro.load(file);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		driver.findElement(By.id(pro.getProperty("Username_id"))).sendKeys(pro.getProperty("Username"));
		driver.findElement(By.xpath(pro.getProperty("Password_xpath"))).sendKeys(pro.getProperty("Password"));
		
		driver.findElement(By.id(pro.getProperty("submit_id"))).click();
		
		String currentUrl  = driver.getCurrentUrl();
		
		
		  if(currentUrl.contains("practicetestautomation.com/logged-in-successfully/")) {
			  System.out.println("Pass");
		  }
		  else
			  System.out.println("fail");
	}

}
