package PageObjects;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class BasePage {
    protected WebDriverWait wait;
    protected WebDriver driver ;
    protected TakesScreenshot ts;
    public BasePage(WebDriver driver){
        this.driver=driver;
        wait=new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void captureScreenshot(WebDriver driver){
        ts = (TakesScreenshot) driver;
        File srcFile = ts.getScreenshotAs(OutputType.FILE);
        File targetFile = new File("test-output/Screenshot/LoginError.png");
        srcFile.renameTo(targetFile);
    }
}
