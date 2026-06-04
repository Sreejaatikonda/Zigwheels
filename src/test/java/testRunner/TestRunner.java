package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
/*import io.cucumber.tetsng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTest;//scenario method overriding
import io.cucumber.tetstng.annotations.DataProvider;*/
@RunWith(Cucumber.class)//comment this
@CucumberOptions(
        features = "src/test/resources",
        //features = "@target/rerun.txt",
        glue = {"stepDefinitions", "hooks"},
        plugin = {"pretty",
                "html:target/cucumber-report.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",//for generating reports
                "rerun:target/rerun.txt"},
        monochrome = true,//avoid junk char in output
        dryRun = false //check whether all step definitions are implemented.
        //tags = "@new-bikes"
        //tags="@invalid"
        //tags="@used-cars"

)
public class TestRunner {//

}