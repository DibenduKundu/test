package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DemoPage {

    WebDriver driver;

    public DemoPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By name = By.id("name");
    private By email = By.id("email");
    private By maleRadio = By.id("male");
    private By mondayCheckbox = By.id("monday");
    private By countryDropdown = By.id("country");
    private By uploadFile = By.id("singleFileInput");
    private By promptBtn = By.id("promptBtn");
    private By resultText = By.id("demo");

    // Actions
    public void openPage() {
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public void enterName(String value) {
        driver.findElement(name).sendKeys(value);
    }

    public void enterEmail(String value) {
        driver.findElement(email).sendKeys(value);
    }

    public void selectGender() {
        driver.findElement(maleRadio).click();
    }

    public void selectDay() {
        driver.findElement(mondayCheckbox).click();
    }

    public void uploadFile(String path) {
        driver.findElement(uploadFile).sendKeys(path);
    }

    public void clickPrompt() {
        driver.findElement(promptBtn).click();
    }

    public String getResultText() {
        return driver.findElement(resultText).getText();
    }
}