package pagefactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage_PF {
	
	WebDriver driver;
	
	@FindBy(id="username")
	WebElement txt_username;
	
	@FindBy(id="password")
	WebElement txtt_password;
	
	@FindBy(id="submit")
	WebElement Submit;
	
	//constructor
	public LoginPage_PF(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//atomic action
	public void enterUN(String username) {
		txt_username.sendKeys(username);
	}
	
	public void enterPW(String password) {
		txtt_password.sendKeys(password);
	}
	
	public void smt() {
		Submit.click();
	}
}
