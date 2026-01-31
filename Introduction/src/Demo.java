import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo {
	
    public static void main(String[] args) {
    	System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
    	WebDriver driver = new ChromeDriver();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    	driver.manage().window().maximize();
    	driver.get("https://qa-practice.netlify.app/");
    	driver.findElement(By.id("auth-shop")).click();
    	driver.findElement(By.id("email")).sendKeys("admin@admin.com");
    	driver.findElement(By.xpath("//input[@id='password']")).sendKeys("admin123");
    	driver.findElement(By.id("submitLoginBtn")).click();
    	//finding links
    	
    	System.out.println(driver.findElements(By.tagName("a")).size());
    	
    	//adding item in carts
    	List <WebElement> pro = driver.findElements(By.className("shop-item-title"));
    	for(int i=0; i<pro.size(); i++) {
    		
    		String s= pro.get(i).getText();
    		
    		if(s.contains("Nokia 105, Black") || s.contains("Apple iPhone 12, 128GB, Black")) {
        		
        		driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
    		}
    	}
    		
    		//inc number in cart
    
            
            WebElement cartRow = driver.findElement(By.xpath("//div[@class='cart-row' and .//span[text()='Apple iPhone 12, 128GB, Black']]"));

            	// Inside that row, find the quantity input
            	WebElement quantityInput = cartRow.findElement(By.xpath("//input[@class='cart-quantity-input']"));

            	// Clear the current value and enter 2
            	quantityInput.clear();        //issue not clearing
            	quantityInput.sendKeys("2");
            	
            //checking price
            	
           System.out.println(driver.findElement(By.xpath("//span[@class='cart-total-price']")).getText());
           driver.findElement(By.xpath("//button[@class='btn btn-primary btn-purchase' and contains(text(), 'PROCEED TO CHECKOUT')]")).click();
           //driver.findElement(By.xpath("//h2[@class='section-header']")).click();
           
           //after checkout
           
           driver.findElement(By.id("phone")).sendKeys("9635036656");
           driver.findElement(By.name("street")).sendKeys("Ranaghat");
           driver.findElement(By.xpath("//input[@class='form-control' and @placeholder='London']")).sendKeys("Ranaghat");
           WebElement dropdown = driver.findElement(By.id("countries_dropdown_menu"));
           Select se = new Select(dropdown);
           se.selectByValue("India");
           
           driver.findElement(By.id("submitOrderBtn")).click();
           
           String msg = driver.findElement(By.id("message")).getText();
           
           System.out.println(msg);
            	
    	
    	driver.quit();
    }
}
 