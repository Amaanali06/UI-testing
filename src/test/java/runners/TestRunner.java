
package runners;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/features",
    glue = {"stepDefinitions", "hooks"},
    plugin = {"pretty", "html:target/cucumber-report.html", "timeline:target/timeline"},
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // Run with: mvn clean test
}