package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features="C:\\Users\\UMESH\\Downloads\\archive\\Vizru_Automation_BDD\\src\\test\\resources\\FeatureFiles\\DealInitiation.feature",
        glue="stepDefinitions",
        dryRun = false,
        monochrome=true,
        plugin= {"pretty","html:Output-Report-json",
                "json:Output-Report-json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "timeline:test-output-thread/",
                "rerun:test-output-Rerun/failedRerun.txt","timeline:test-output-thread/"},
        tags="@smoke"
)
public class DealCreateRunner {
}
