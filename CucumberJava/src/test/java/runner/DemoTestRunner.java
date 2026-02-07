package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "I:\\NewSelenium\\CucumberJava\\src\\test\\resources\\Features\\Demo.feature",
    glue = {"steps", "hooks"},
    tags = "@Smoke",
    plugin = {"pretty", "html:target/report.html"},
    monochrome = true
)
public class DemoTestRunner {
}