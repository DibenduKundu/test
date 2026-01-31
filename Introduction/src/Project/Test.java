package Project;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	driver.manage().window().maximize();
    	
    	Properties pro = new Properties();
    	FileInputStream file = new FileInputStream("I:\\NewSelenium\\Introduction\\src\\config.properties");
    	
    	pro.load(file);
    	
    	System.out.println(pro.getProperty("name"));
    	
    	driver.get(pro.getProperty("url"));
    	

	}

}
