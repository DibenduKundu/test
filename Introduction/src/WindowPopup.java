import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class WindowPopup {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	driver.manage().window().maximize();
    	
    	driver.get("https://www.dummysoftware.com/popupdummy_testpage.html");
    	
    	driver.findElement(By.xpath("//input[@value='Safe New Window']")).click();
    	
    	Set<String> s = driver.getWindowHandles();
    	
    	Iterator <String> st= s.iterator();
    	
    	String parentid = st.next();
    	String cid = st.next();
    	
    	driver.switchTo().window(cid);
    	
    	System.out.println(driver.getTitle());
    	
    	driver.close();
    	
    	driver.switchTo().window(parentid);
    	
    	System.out.println(driver.getTitle());

	}

}
