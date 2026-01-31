package Steps;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "I:/NewSelenium/CucumberJava/src/test/resources/Features/BasicTag.feature",
    glue = "Steps",
    tags= "@Smoke",
    monochrome = true,
    plugin = {"pretty", "json:target/JSONReports/report.json"}
)
public class TestRunner {
    
}
