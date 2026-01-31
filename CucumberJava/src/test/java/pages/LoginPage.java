package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	By txt_username = By.id("username");
	By txt_password = By.id("password");
	By txt_submit = By.id("submit");
	
	
	public LoginPage(WebDriver driver){
		this.driver=driver;
	}
	
	
	public void EnterUserName(String username) {
		driver.findElement(txt_username).sendKeys(username);;
	}
	
	public void EnterPassword(String Passw0rd) {
		driver.findElement(txt_password).sendKeys(Passw0rd);
	}
	
	public void Submit() {
		driver.findElement(txt_submit).click();
	}

}
