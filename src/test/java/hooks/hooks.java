package hooks;

import factory.baseclass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class hooks {

    public static WebDriver driver;
    Properties p;

    @Before
    public void setup() throws IOException {

        System.out.println("Browser launching ");

        //WebDriverManager.edgedriver().setup();
        driver = baseclass.initializeBrowser();
        p=baseclass.getProperties();
        driver.get(p.getProperty("appURL"));

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    @After
    public void tearDown() {

        System.out.println("Closing browser ");

        if (driver != null) {
            driver.quit();
        }
    }

    @AfterStep
    public void takeScreenshot(Scenario scenario) {

        if (scenario.isFailed()) {

            TakesScreenshot ts = (TakesScreenshot) driver;
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", scenario.getName());
        }
    }
}
