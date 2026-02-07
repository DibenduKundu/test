package Steps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.java.en.*;
import pages.DemoPage;
import utils.DemoDriverFactory;

public class Demo {

    WebDriver driver = DemoDriverFactory.getDriver();
    DemoPage demoPage = new DemoPage(driver);

    @Given("user on the testing page")
    public void user_on_the_testing_page() {
        demoPage.openPage();
    }

    @When("user on the current page make it maximize and add waits")
    public void verify_title() {
        assertEquals(
            "Automation Testing Practice",
            demoPage.getTitle()
        );
    }

    @Then("add name on name section")
    public void add_name() {
        demoPage.enterName("Dibendu");
    }

    @Then("add email on email section")
    public void add_email() {
        demoPage.enterEmail("dibendukundu5@gmail.com");
    }

    @Then("click on gender")
    public void click_gender() {
        demoPage.selectGender();
    }

    @Then("click on days")
    public void click_days() {
        demoPage.selectDay();
    }

    @Then("from drop down select country")
    public void select_country() {
        new Select(driver.findElement(org.openqa.selenium.By.id("country")))
            .selectByValue("india");
    }

    @Then("upload an file")
    public void upload_file() {
        demoPage.uploadFile("C:/Users/diben/Downloads/ss.png");
    }

    @Then("click on promt alert")
    public void handle_prompt() {
        demoPage.clickPrompt();
        Alert alert = driver.switchTo().alert();
        alert.sendKeys("Harry Potter");
        alert.accept();
    }

    @Then("check the name on that")
    public void check_result() {
        String text = demoPage.getResultText();
        assertTrue(text.contains("Harry Potter"));
    }
}