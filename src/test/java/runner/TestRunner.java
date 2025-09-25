package runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/Login.feature", // path to your .feature files
        glue = {"StepDefination","hooks"},// your step definition package
        dryRun = true,
        plugin = {"pretty", "html:target/cucumber-report.html",
//        "xml:target/cucumber-report.xml",
        "json:target/cucumber-report.json"},
        tags= "@Login or @smoke",
        monochrome = true
)

public class TestRunner {
}
