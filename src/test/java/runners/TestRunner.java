package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.openqa.selenium.remote.tracing.Tags;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps", "hooks"},
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = true
        //tags="@Buttons" bu sadece bunu mesela çalıştırmaya yarar.
        //updated 08.13.2025

)
public class  TestRunner extends AbstractTestNGCucumberTests {
}
//new commit.
//aysel
